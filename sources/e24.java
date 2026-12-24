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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e24 {
    public static final int[] h = {p0c.la, p0c.lb, p0c.xi, p0c.ye, p0c.ze, p0c.Ae, p0c.Be, p0c.Ce};
    public boolean a;
    public boolean b;
    public w1c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public e24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new w1c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        d24 d24Var = new d24();
        d24Var.b = tL_theme;
        d24Var.d = 0;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.b = tL_theme;
        d24Var2.d = 1;
        arrayList.add(d24Var2);
    }

    public static e24 a(int i) {
        e24 e24Var = new e24(i);
        e24Var.e = "❌";
        e24Var.c = w1c.d("❌");
        e24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        e24Var.b = true;
        d24 d24Var = new d24();
        d24Var.a = d(true);
        ArrayList arrayList = e24Var.f;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.a = d(false);
        arrayList.add(d24Var2);
        return e24Var;
    }

    public static e24 b(int i) {
        e24 e24Var = new e24(i);
        e24Var.e = "🏠";
        e24Var.c = w1c.d("🏠");
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(e24Var.e);
        d24 d24Var = new d24();
        d24Var.a = p0c.P0("Blue");
        d24Var.e = 99;
        ArrayList arrayList = e24Var.f;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.a = p0c.P0("Day");
        d24Var2.e = 9;
        arrayList.add(d24Var2);
        d24 d24Var3 = new d24();
        d24Var3.a = p0c.P0("Night");
        d24Var3.e = 0;
        arrayList.add(d24Var3);
        d24 d24Var4 = new d24();
        d24Var4.a = p0c.P0("Dark Blue");
        d24Var4.e = 0;
        arrayList.add(d24Var4);
        return e24Var;
    }

    public static e24 c(int i, TLRPC.TL_theme tL_theme) {
        e24 e24Var = new e24(i);
        String str = tL_theme.emoticon;
        e24Var.e = str;
        e24Var.c = new w1c(str, null);
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            d24 d24Var = new d24();
            d24Var.b = tL_theme;
            d24Var.d = i2;
            e24Var.f.add(d24Var);
        }
        return e24Var;
    }

    public static o0c d(boolean z) {
        o0c B0 = z ? p0c.J : p0c.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = p0c.P0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = p0c.P0(z ? "Dark Blue" : "Blue");
            }
        }
        return new o0c(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return p0c.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return p0c.D0(i);
    }

    public static void o(int i, long j, cqc cqcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.g3(new an3(i, u9d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new b82(cqcVar, (byte) 1)));
        } else {
            hh2.e(i);
            hh2.s.b(new hu(j, (Object) new vu0(i, j, cqcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(o0c o0cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        n0c n0cVar;
        if (o0cVar != null) {
            if (i < 0 || (sparseArray = o0cVar.b0) == null || !((n0cVar = (n0c) sparseArray.get(i)) == null || n0cVar.z)) {
                if (o0cVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (o0cVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (o0cVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (o0cVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (o0cVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, o0cVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return c6c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return uz6.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        n0c n0cVar;
        SparseIntArray S0;
        int indexOfKey;
        o0c o0cVar;
        n0c n0cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((d24) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        o0c i3 = i(i2);
        if (i3 == null) {
            int i4 = ((d24) arrayList.get(i2)).d;
            es5 es5Var = (es5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((d24) arrayList.get(i2)).b;
            o0c P0 = es5Var != null ? p0c.P0(p0c.p0(((d24) es5Var).b(i4))) : p0c.P0("Blue");
            if (P0 != null) {
                o0c o0cVar2 = new o0c(P0);
                if (es5Var != null) {
                    d24 d24Var = (d24) es5Var;
                    n0cVar2 = o0cVar2.c(d24Var.a(), d24Var.b(i4), tL_theme, i, true);
                } else {
                    n0cVar2 = null;
                }
                if (n0cVar2 != null) {
                    o0cVar2.u(n0cVar2.a);
                }
                n0cVar = n0cVar2;
                i3 = o0cVar2;
            }
            n0cVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                n0cVar = (n0c) sparseArray.get(((d24) arrayList.get(i2)).e);
            }
            n0cVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            S0 = p0c.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            S0 = str != null ? p0c.S0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((d24) arrayList.get(i2)).g = strArr[0];
        if (n0cVar != null) {
            SparseIntArray clone = S0.clone();
            n0cVar.d(S0, clone);
            w1c w1cVar = this.c;
            if (w1cVar != null && !TextUtils.isEmpty(w1cVar.b) && (o0cVar = n0cVar.b) != null && o0cVar.b == null && !o0cVar.o()) {
                n0c.g(clone);
            }
            S0 = clone;
        }
        SparseIntArray sparseIntArray2 = p0c.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((d24) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i5 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i6 = iArr[i5];
                int indexOfKey2 = S0.indexOfKey(i6);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i6, S0.valueAt(indexOfKey2));
                } else {
                    int i7 = sparseIntArray2.get(i6, -1);
                    if (i7 >= 0 && (indexOfKey = S0.indexOfKey(i7)) >= 0) {
                        sparseIntArray3.put(i6, S0.valueAt(indexOfKey));
                    }
                }
                i5++;
            } catch (Exception e) {
                zf4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((d24) this.f.get(i)).a();
    }

    public final o0c i(int i) {
        return ((d24) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        d24 d24Var = (d24) this.f.get(i);
        TLRPC.ThemeSettings b = d24Var.b(d24Var.d);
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
                ((d24) arrayList.get(i2)).h = f(g, p0c.la);
                ((d24) arrayList.get(i2)).i = f(g, p0c.lb);
                ((d24) arrayList.get(i2)).j = f(g, p0c.xi);
                ((d24) arrayList.get(i2)).k = g.get(p0c.ye, 0);
                ((d24) arrayList.get(i2)).l = g.get(p0c.ze, 0);
                ((d24) arrayList.get(i2)).m = g.get(p0c.Ae, 0);
                ((d24) arrayList.get(i2)).n = g.get(p0c.Be, 0);
                d24 d24Var = (d24) arrayList.get(i2);
                g.get(p0c.Ce, 0);
                d24Var.getClass();
                if (((d24) arrayList.get(i2)).a != null && ((d24) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((d24) arrayList.get(i2)).e >= 0 ? ((d24) arrayList.get(i2)).e : ((d24) arrayList.get(i2)).a.Z) == 99) {
                        ((d24) arrayList.get(i2)).k = -2368069;
                        ((d24) arrayList.get(i2)).l = -9722489;
                        ((d24) arrayList.get(i2)).m = -2762611;
                        ((d24) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new c24(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) hh2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = phf.b("thumb_" + h2);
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
            gu5 c = gu5.c(uf4.y(document.thumbs, xw7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.z1 = false;
            imageReceiver.b0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new f12((Object) resultCallback, h2, (byte) 5);
            fu5.z().J(imageReceiver, null);
        }
    }

    public e24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public e24(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = w1c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        d24 d24Var = new d24();
        d24Var.c = tL_chatThemeUniqueGift;
        d24Var.d = 0;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.c = tL_chatThemeUniqueGift;
        d24Var2.d = 1;
        arrayList.add(d24Var2);
    }
}
