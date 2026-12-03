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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h14 {
    public static final int[] h = {wtb.ra, wtb.rb, wtb.Fi, wtb.Ee, wtb.Fe, wtb.Ge, wtb.He, wtb.Ie};
    public boolean a;
    public boolean b;
    public zub c;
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
        this.c = new zub(str, null);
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
        h14Var.c = zub.d("❌");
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
        h14Var.c = zub.d("🏠");
        h14Var.d = TLRPC.ChatTheme.ofEmoticon(h14Var.e);
        g14 g14Var = new g14();
        g14Var.a = wtb.O0("Blue");
        g14Var.e = 99;
        ArrayList arrayList = h14Var.f;
        arrayList.add(g14Var);
        g14 g14Var2 = new g14();
        g14Var2.a = wtb.O0("Day");
        g14Var2.e = 9;
        arrayList.add(g14Var2);
        g14 g14Var3 = new g14();
        g14Var3.a = wtb.O0("Night");
        g14Var3.e = 0;
        arrayList.add(g14Var3);
        g14 g14Var4 = new g14();
        g14Var4.a = wtb.O0("Dark Blue");
        g14Var4.e = 0;
        arrayList.add(g14Var4);
        return h14Var;
    }

    public static h14 c(int i, TLRPC.TL_theme tL_theme) {
        h14 h14Var = new h14(i);
        String str = tL_theme.emoticon;
        h14Var.e = str;
        h14Var.c = new zub(str, null);
        h14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            g14 g14Var = new g14();
            g14Var.b = tL_theme;
            g14Var.d = i2;
            h14Var.f.add(g14Var);
        }
        return h14Var;
    }

    public static vtb d(boolean z) {
        vtb B0 = z ? wtb.J : wtb.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = wtb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = wtb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new vtb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return wtb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        return wtb.D0(i);
    }

    public static void o(int i, long j, pic picVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            ol.d3(new dm3(i, x1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new a82(picVar, (byte) 1)));
        } else {
            qg2.e(i);
            qg2.s.c(new vt(j, (Object) new ou0(i, j, picVar, wallPaper), (byte) 9));
        }
    }

    public static void q(vtb vtbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        utb utbVar;
        if (vtbVar != null) {
            if (i < 0 || (sparseArray = vtbVar.b0) == null || !((utbVar = (utb) sparseArray.get(i)) == null || utbVar.z)) {
                if (vtbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (vtbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (vtbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (vtbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (vtbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, vtbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return yyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return gw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        utb utbVar;
        SparseIntArray R0;
        int indexOfKey;
        vtb vtbVar;
        utb utbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((g14) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        vtb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((g14) arrayList.get(i2)).d;
            bp5 bp5Var = (bp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((g14) arrayList.get(i2)).b;
            vtb O0 = bp5Var != null ? wtb.O0(wtb.q0(((g14) bp5Var).b(i4))) : wtb.O0("Blue");
            if (O0 != null) {
                vtb vtbVar2 = new vtb(O0);
                if (bp5Var != null) {
                    g14 g14Var = (g14) bp5Var;
                    utbVar2 = vtbVar2.c(g14Var.a(), g14Var.b(i4), tL_theme, i, true);
                } else {
                    utbVar2 = null;
                }
                if (utbVar2 != null) {
                    vtbVar2.u(utbVar2.a);
                }
                utbVar = utbVar2;
                i3 = vtbVar2;
            }
            utbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                utbVar = (utb) sparseArray.get(((g14) arrayList.get(i2)).e);
            }
            utbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = wtb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? wtb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((g14) arrayList.get(i2)).g = strArr[0];
        if (utbVar != null) {
            SparseIntArray clone = R0.clone();
            utbVar.d(R0, clone);
            zub zubVar = this.c;
            if (zubVar != null && !TextUtils.isEmpty(zubVar.b) && (vtbVar = utbVar.b) != null && vtbVar.b == null && !vtbVar.o()) {
                utb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = wtb.im;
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
                ue4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((g14) this.f.get(i)).a();
    }

    public final vtb i(int i) {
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
                ((g14) arrayList.get(i2)).h = f(g, wtb.ra);
                ((g14) arrayList.get(i2)).i = f(g, wtb.rb);
                ((g14) arrayList.get(i2)).j = f(g, wtb.Fi);
                ((g14) arrayList.get(i2)).k = g.get(wtb.Ee, 0);
                ((g14) arrayList.get(i2)).l = g.get(wtb.Fe, 0);
                ((g14) arrayList.get(i2)).m = g.get(wtb.Ge, 0);
                ((g14) arrayList.get(i2)).n = g.get(wtb.He, 0);
                g14 g14Var = (g14) arrayList.get(i2);
                g.get(wtb.Ie, 0);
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
            bitmap = s9f.b("thumb_" + h2);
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
            cr5 c = cr5.c(pe4.x(document.thumbs, ds7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new h12((Object) resultCallback, h2, (byte) 5);
            br5.z().J(imageReceiver, null);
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
        this.c = zub.c(tL_chatThemeUniqueGift);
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
