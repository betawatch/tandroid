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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i14 {
    public static final int[] h = {wtb.ra, wtb.rb, wtb.Fi, wtb.Ee, wtb.Fe, wtb.Ge, wtb.He, wtb.Ie};
    public boolean a;
    public boolean b;
    public zub c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public i14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new zub(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        h14 h14Var = new h14();
        h14Var.b = tL_theme;
        h14Var.d = 0;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.b = tL_theme;
        h14Var2.d = 1;
        arrayList.add(h14Var2);
    }

    public static i14 a(int i) {
        i14 i14Var = new i14(i);
        i14Var.e = "❌";
        i14Var.c = zub.d("❌");
        i14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        i14Var.b = true;
        h14 h14Var = new h14();
        h14Var.a = d(true);
        ArrayList arrayList = i14Var.f;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.a = d(false);
        arrayList.add(h14Var2);
        return i14Var;
    }

    public static i14 b(int i) {
        i14 i14Var = new i14(i);
        i14Var.e = "🏠";
        i14Var.c = zub.d("🏠");
        i14Var.d = TLRPC.ChatTheme.ofEmoticon(i14Var.e);
        h14 h14Var = new h14();
        h14Var.a = wtb.O0("Blue");
        h14Var.e = 99;
        ArrayList arrayList = i14Var.f;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.a = wtb.O0("Day");
        h14Var2.e = 9;
        arrayList.add(h14Var2);
        h14 h14Var3 = new h14();
        h14Var3.a = wtb.O0("Night");
        h14Var3.e = 0;
        arrayList.add(h14Var3);
        h14 h14Var4 = new h14();
        h14Var4.a = wtb.O0("Dark Blue");
        h14Var4.e = 0;
        arrayList.add(h14Var4);
        return i14Var;
    }

    public static i14 c(int i, TLRPC.TL_theme tL_theme) {
        i14 i14Var = new i14(i);
        String str = tL_theme.emoticon;
        i14Var.e = str;
        i14Var.c = new zub(str, null);
        i14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            h14 h14Var = new h14();
            h14Var.b = tL_theme;
            h14Var.d = i2;
            i14Var.f.add(h14Var);
        }
        return i14Var;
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
            ve4.g(e, true);
        }
        return wtb.D0(i);
    }

    public static void o(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            pl.e3(new em3(i, y1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new b82(qicVar, (byte) 1)));
        } else {
            rg2.e(i);
            rg2.s.b(new wt(j, (Object) new pu0(i, j, qicVar, wallPaper), (byte) 9));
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
            return iw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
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
        SparseIntArray sparseIntArray = ((h14) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        vtb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((h14) arrayList.get(i2)).d;
            dp5 dp5Var = (dp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((h14) arrayList.get(i2)).b;
            vtb O0 = dp5Var != null ? wtb.O0(wtb.q0(((h14) dp5Var).b(i4))) : wtb.O0("Blue");
            if (O0 != null) {
                vtb vtbVar2 = new vtb(O0);
                if (dp5Var != null) {
                    h14 h14Var = (h14) dp5Var;
                    utbVar2 = vtbVar2.c(h14Var.a(), h14Var.b(i4), tL_theme, i, true);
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
                utbVar = (utb) sparseArray.get(((h14) arrayList.get(i2)).e);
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
        ((h14) arrayList.get(i2)).g = strArr[0];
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
        ((h14) arrayList.get(i2)).f = sparseIntArray3;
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
        return ((h14) this.f.get(i)).a();
    }

    public final vtb i(int i) {
        return ((h14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        h14 h14Var = (h14) this.f.get(i);
        TLRPC.ThemeSettings b = h14Var.b(h14Var.d);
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
                ((h14) arrayList.get(i2)).h = f(g, wtb.ra);
                ((h14) arrayList.get(i2)).i = f(g, wtb.rb);
                ((h14) arrayList.get(i2)).j = f(g, wtb.Fi);
                ((h14) arrayList.get(i2)).k = g.get(wtb.Ee, 0);
                ((h14) arrayList.get(i2)).l = g.get(wtb.Fe, 0);
                ((h14) arrayList.get(i2)).m = g.get(wtb.Ge, 0);
                ((h14) arrayList.get(i2)).n = g.get(wtb.He, 0);
                h14 h14Var = (h14) arrayList.get(i2);
                g.get(wtb.Ie, 0);
                h14Var.getClass();
                if (((h14) arrayList.get(i2)).a != null && ((h14) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((h14) arrayList.get(i2)).e >= 0 ? ((h14) arrayList.get(i2)).e : ((h14) arrayList.get(i2)).a.Z) == 99) {
                        ((h14) arrayList.get(i2)).k = -2368069;
                        ((h14) arrayList.get(i2)).l = -9722489;
                        ((h14) arrayList.get(i2)).m = -2762611;
                        ((h14) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new g14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) rg2.e(this.g).a.get(Long.valueOf(h2));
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
            er5 c = er5.c(qe4.x(document.thumbs, es7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new i12((Object) resultCallback, h2, (byte) 5);
            dr5.z().J(imageReceiver, null);
        }
    }

    public i14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public i14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = zub.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        h14 h14Var = new h14();
        h14Var.c = tL_chatThemeUniqueGift;
        h14Var.d = 0;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.c = tL_chatThemeUniqueGift;
        h14Var2.d = 1;
        arrayList.add(h14Var2);
    }
}
