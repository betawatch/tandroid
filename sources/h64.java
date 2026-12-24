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
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h64 {
    public static final int[] h = {l8c.la, l8c.lb, l8c.xi, l8c.ye, l8c.ze, l8c.Ae, l8c.Be, l8c.Ce};
    public boolean a;
    public boolean b;
    public s9c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public h64(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new s9c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        g64 g64Var = new g64();
        g64Var.b = tL_theme;
        g64Var.d = 0;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.b = tL_theme;
        g64Var2.d = 1;
        arrayList.add(g64Var2);
    }

    public static h64 a(int i) {
        h64 h64Var = new h64(i);
        h64Var.e = "❌";
        h64Var.c = s9c.d("❌");
        h64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        h64Var.b = true;
        g64 g64Var = new g64();
        g64Var.a = d(true);
        ArrayList arrayList = h64Var.f;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.a = d(false);
        arrayList.add(g64Var2);
        return h64Var;
    }

    public static h64 b(int i) {
        h64 h64Var = new h64(i);
        h64Var.e = "🏠";
        h64Var.c = s9c.d("🏠");
        h64Var.d = TLRPC.ChatTheme.ofEmoticon(h64Var.e);
        g64 g64Var = new g64();
        g64Var.a = l8c.Q0("Blue");
        g64Var.e = 99;
        ArrayList arrayList = h64Var.f;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.a = l8c.Q0("Day");
        g64Var2.e = 9;
        arrayList.add(g64Var2);
        g64 g64Var3 = new g64();
        g64Var3.a = l8c.Q0("Night");
        g64Var3.e = 0;
        arrayList.add(g64Var3);
        g64 g64Var4 = new g64();
        g64Var4.a = l8c.Q0("Dark Blue");
        g64Var4.e = 0;
        arrayList.add(g64Var4);
        return h64Var;
    }

    public static h64 c(int i, TLRPC.TL_theme tL_theme) {
        h64 h64Var = new h64(i);
        String str = tL_theme.emoticon;
        h64Var.e = str;
        h64Var.c = new s9c(str, null);
        h64Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            g64 g64Var = new g64();
            g64Var.b = tL_theme;
            g64Var.d = i2;
            h64Var.f.add(g64Var);
        }
        return h64Var;
    }

    public static k8c d(boolean z) {
        k8c B0 = z ? l8c.J : l8c.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = l8c.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = l8c.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new k8c(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return l8c.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        return l8c.D0(i);
    }

    public static void p(int i, long j, kyc kycVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            cn.g3(new tq3(i, kjd.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new ga2(kycVar, (byte) 1)));
        } else {
            oj2.e(i);
            oj2.s.b(new jv(j, (Object) new mw0(i, j, kycVar, wallPaper), (byte) 9));
        }
    }

    public static void r(k8c k8cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        j8c j8cVar;
        if (k8cVar != null) {
            if (i < 0 || (sparseArray = k8cVar.e0) == null || !((j8cVar = (j8c) sparseArray.get(i)) == null || j8cVar.z)) {
                if (k8cVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (k8cVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (k8cVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (k8cVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (k8cVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, k8cVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return aec.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return x57.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        j8c j8cVar;
        SparseIntArray T0;
        int indexOfKey;
        k8c k8cVar;
        j8c j8cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((g64) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        k8c j = j(i2);
        if (j == null) {
            int i3 = ((g64) arrayList.get(i2)).d;
            sx5 sx5Var = (sx5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((g64) arrayList.get(i2)).b;
            k8c Q0 = sx5Var != null ? l8c.Q0(l8c.p0(((g64) sx5Var).b(i3))) : l8c.Q0("Blue");
            if (Q0 != null) {
                k8c k8cVar2 = new k8c(Q0);
                if (sx5Var != null) {
                    g64 g64Var = (g64) sx5Var;
                    j8cVar2 = k8cVar2.c(g64Var.a(), g64Var.b(i3), tL_theme, i, true);
                } else {
                    j8cVar2 = null;
                }
                if (j8cVar2 != null) {
                    k8cVar2.u(j8cVar2.a);
                }
                j8cVar = j8cVar2;
                j = k8cVar2;
            }
            j8cVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                j8cVar = (j8c) sparseArray.get(((g64) arrayList.get(i2)).e);
            }
            j8cVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = l8c.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? l8c.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((g64) arrayList.get(i2)).g = strArr[0];
        if (j8cVar != null) {
            SparseIntArray clone = T0.clone();
            j8cVar.d(T0, clone);
            s9c s9cVar = this.c;
            if (s9cVar != null && !TextUtils.isEmpty(s9cVar.b) && (k8cVar = j8cVar.b) != null && k8cVar.b == null && !k8cVar.o()) {
                j8c.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = l8c.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((g64) arrayList.get(i2)).f = sparseIntArray3;
        while (true) {
            try {
                int[] iArr = h;
                if (i4 >= iArr.length) {
                    return sparseIntArray3;
                }
                int i5 = iArr[i4];
                int indexOfKey2 = T0.indexOfKey(i5);
                if (indexOfKey2 >= 0) {
                    sparseIntArray3.put(i5, T0.valueAt(indexOfKey2));
                } else {
                    int i6 = sparseIntArray2.get(i5, -1);
                    if (i6 >= 0 && (indexOfKey = T0.indexOfKey(i6)) >= 0) {
                        sparseIntArray3.put(i5, T0.valueAt(indexOfKey));
                    }
                }
                i4++;
            } catch (Exception e) {
                tk4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final TL_stars.TL_starGiftUnique h() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (!(chatTheme instanceof TLRPC.TL_chatThemeUniqueGift)) {
            return null;
        }
        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) starGift;
        }
        return null;
    }

    public final long i(int i) {
        return ((g64) this.f.get(i)).a();
    }

    public final k8c j(int i) {
        return ((g64) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper k(int i) {
        g64 g64Var = (g64) this.f.get(i);
        TLRPC.ThemeSettings b = g64Var.b(g64Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void l() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean m() {
        return this.a || this.b;
    }

    public final void n(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i2) != null) {
                SparseIntArray g = g(i, i2);
                ((g64) arrayList.get(i2)).h = f(g, l8c.la);
                ((g64) arrayList.get(i2)).i = f(g, l8c.lb);
                ((g64) arrayList.get(i2)).j = f(g, l8c.xi);
                ((g64) arrayList.get(i2)).k = g.get(l8c.ye, 0);
                ((g64) arrayList.get(i2)).l = g.get(l8c.ze, 0);
                ((g64) arrayList.get(i2)).m = g.get(l8c.Ae, 0);
                ((g64) arrayList.get(i2)).n = g.get(l8c.Be, 0);
                g64 g64Var = (g64) arrayList.get(i2);
                g.get(l8c.Ce, 0);
                g64Var.getClass();
                if (((g64) arrayList.get(i2)).a != null && ((g64) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((g64) arrayList.get(i2)).e >= 0 ? ((g64) arrayList.get(i2)).e : ((g64) arrayList.get(i2)).a.c0) == 99) {
                        ((g64) arrayList.get(i2)).k = -2368069;
                        ((g64) arrayList.get(i2)).l = -9722489;
                        ((g64) arrayList.get(i2)).m = -2762611;
                        ((g64) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long i2 = i(i);
            p(this.g, k.id, new f64(resultCallback, i2, (byte) 0), k);
        }
    }

    public final void q(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        if (i2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) oj2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = srf.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = k.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
            }
        } else {
            xz5 c = xz5.c(ok4.y(document.thumbs, j38.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.c0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new l32((Object) resultCallback, i2, (byte) 5);
            wz5.z().J(imageReceiver, null);
        }
    }

    public h64(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public h64(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = s9c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        g64 g64Var = new g64();
        g64Var.c = tL_chatThemeUniqueGift;
        g64Var.d = 0;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.c = tL_chatThemeUniqueGift;
        g64Var2.d = 1;
        arrayList.add(g64Var2);
    }
}
