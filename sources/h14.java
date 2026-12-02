// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class h14 {
    public static final int[] h = {xtb.ra, xtb.rb, xtb.Fi, xtb.Ee, xtb.Fe, xtb.Ge, xtb.He, xtb.Ie};
    public boolean a;
    public boolean b;
    public avb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public h14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new avb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        g14 g14Var = new g14();
        g14Var.b = tL_theme;
        g14Var.d = 0;
        arrayList.add(g14Var);
        g14 g14Var2 = new g14();
        g14Var2.b = tL_theme;
        g14Var2.d = 1;
        arrayList.add(g14Var2);
    }

    public static h14 a(int i) {
        h14 h14Var = new h14(i);
        h14Var.e = "❌";
        h14Var.c = avb.d("❌");
        h14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        h14Var.b = true;
        g14 g14Var = new g14();
        g14Var.a = d(true);
        ArrayList arrayList = h14Var.f;
        arrayList.add(g14Var);
        g14 g14Var2 = new g14();
        g14Var2.a = d(false);
        arrayList.add(g14Var2);
        return h14Var;
    }

    public static h14 b(int i) {
        h14 h14Var = new h14(i);
        h14Var.e = "🏠";
        h14Var.c = avb.d("🏠");
        h14Var.d = TLRPC.ChatTheme.ofEmoticon(h14Var.e);
        g14 g14Var = new g14();
        g14Var.a = xtb.O0("Blue");
        g14Var.e = 99;
        ArrayList arrayList = h14Var.f;
        arrayList.add(g14Var);
        g14 g14Var2 = new g14();
        g14Var2.a = xtb.O0("Day");
        g14Var2.e = 9;
        arrayList.add(g14Var2);
        g14 g14Var3 = new g14();
        g14Var3.a = xtb.O0("Night");
        g14Var3.e = 0;
        arrayList.add(g14Var3);
        g14 g14Var4 = new g14();
        g14Var4.a = xtb.O0("Dark Blue");
        g14Var4.e = 0;
        arrayList.add(g14Var4);
        return h14Var;
    }

    public static h14 c(int i, TLRPC.TL_theme tL_theme) {
        h14 h14Var = new h14(i);
        String str = tL_theme.emoticon;
        h14Var.e = str;
        h14Var.c = new avb(str, null);
        h14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            g14 g14Var = new g14();
            g14Var.b = tL_theme;
            g14Var.d = i2;
            h14Var.f.add(g14Var);
        }
        return h14Var;
    }

    public static wtb d(boolean z) {
        wtb B0 = z ? xtb.J : xtb.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = xtb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = xtb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new wtb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return xtb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        return xtb.D0(i);
    }

    public static void o(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            ol.d3(new dm3(i, y1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new a82(qicVar, (byte) 1)));
        } else {
            qg2.e(i);
            qg2.s.c(new vt(j, (Object) new ou0(i, j, qicVar, wallPaper), (byte) 9));
        }
    }

    public static void q(wtb wtbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        vtb vtbVar;
        if (wtbVar != null) {
            if (i < 0 || (sparseArray = wtbVar.b0) == null || !((vtbVar = (vtb) sparseArray.get(i)) == null || vtbVar.z)) {
                if (wtbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (wtbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (wtbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (wtbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (wtbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, wtbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return zyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return hw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        vtb vtbVar;
        SparseIntArray R0;
        int indexOfKey;
        wtb wtbVar;
        vtb vtbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((g14) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        wtb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((g14) arrayList.get(i2)).d;
            cp5 cp5Var = (cp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((g14) arrayList.get(i2)).b;
            wtb O0 = cp5Var != null ? xtb.O0(xtb.q0(((g14) cp5Var).b(i4))) : xtb.O0("Blue");
            if (O0 != null) {
                wtb wtbVar2 = new wtb(O0);
                if (cp5Var != null) {
                    g14 g14Var = (g14) cp5Var;
                    vtbVar2 = wtbVar2.c(g14Var.a(), g14Var.b(i4), tL_theme, i, true);
                } else {
                    vtbVar2 = null;
                }
                if (vtbVar2 != null) {
                    wtbVar2.u(vtbVar2.a);
                }
                vtbVar = vtbVar2;
                i3 = wtbVar2;
            }
            vtbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                vtbVar = (vtb) sparseArray.get(((g14) arrayList.get(i2)).e);
            }
            vtbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = xtb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? xtb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((g14) arrayList.get(i2)).g = strArr[0];
        if (vtbVar != null) {
            SparseIntArray clone = R0.clone();
            vtbVar.d(R0, clone);
            avb avbVar = this.c;
            if (avbVar != null && !TextUtils.isEmpty(avbVar.b) && (wtbVar = vtbVar.b) != null && wtbVar.b == null && !wtbVar.o()) {
                vtb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = xtb.im;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((g14) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i5 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i6 = iArr[i5];
                int indexOfKey2 = R0.indexOfKey(i6);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i6, R0.valueAt(indexOfKey2));
                } else {
                    int i7 = sparseIntArray2.get(i6, -1);
                    if (i7 >= 0 && (indexOfKey = R0.indexOfKey(i7)) >= 0) {
                        sparseIntArray3.put(i6, R0.valueAt(indexOfKey));
                    }
                }
                i5++;
            } catch (Exception e) {
                ve4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((g14) this.f.get(i)).a();
    }

    public final wtb i(int i) {
        return ((g14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        g14 g14Var = (g14) this.f.get(i);
        TLRPC.ThemeSettings b = g14Var.b(g14Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void k() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean l() {
        return this.a || this.b;
    }

    public final void m(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i2) != null) {
                SparseIntArray g = g(i, i2);
                ((g14) arrayList.get(i2)).h = f(g, xtb.ra);
                ((g14) arrayList.get(i2)).i = f(g, xtb.rb);
                ((g14) arrayList.get(i2)).j = f(g, xtb.Fi);
                ((g14) arrayList.get(i2)).k = g.get(xtb.Ee, 0);
                ((g14) arrayList.get(i2)).l = g.get(xtb.Fe, 0);
                ((g14) arrayList.get(i2)).m = g.get(xtb.Ge, 0);
                ((g14) arrayList.get(i2)).n = g.get(xtb.He, 0);
                g14 g14Var = (g14) arrayList.get(i2);
                g.get(xtb.Ie, 0);
                g14Var.getClass();
                if (((g14) arrayList.get(i2)).a != null && ((g14) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((g14) arrayList.get(i2)).e >= 0 ? ((g14) arrayList.get(i2)).e : ((g14) arrayList.get(i2)).a.Z) == 99) {
                        ((g14) arrayList.get(i2)).k = -2368069;
                        ((g14) arrayList.get(i2)).l = -9722489;
                        ((g14) arrayList.get(i2)).m = -2762611;
                        ((g14) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void n(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long h2 = h(i);
            o(this.g, j.id, new f14(resultCallback, h2, (byte) 0), j);
        }
    }

    public final void p(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long h2 = h(i);
        if (h2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) qg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = t9f.b("thumb_" + h2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = j.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), null));
            }
        } else {
            dr5 c = dr5.c(qe4.x(document.thumbs, es7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new h12((Object) resultCallback, h2, (byte) 5);
            cr5.z().J(imageReceiver, null);
        }
    }

    public h14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public h14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = avb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        g14 g14Var = new g14();
        g14Var.c = tL_chatThemeUniqueGift;
        g14Var.d = 0;
        arrayList.add(g14Var);
        g14 g14Var2 = new g14();
        g14Var2.c = tL_chatThemeUniqueGift;
        g14Var2.d = 1;
        arrayList.add(g14Var2);
    }
}
