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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a64 {
    public static final int[] h = {fqd.la, fqd.lb, fqd.xi, fqd.ye, fqd.ze, fqd.Ae, fqd.Be, fqd.Ce};
    public boolean a;
    public boolean b;
    public mrd c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public a64(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new mrd(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        z54 z54Var = new z54();
        z54Var.b = tL_theme;
        z54Var.d = 0;
        arrayList.add(z54Var);
        z54 z54Var2 = new z54();
        z54Var2.b = tL_theme;
        z54Var2.d = 1;
        arrayList.add(z54Var2);
    }

    public static a64 a(int i) {
        a64 a64Var = new a64(i);
        a64Var.e = "❌";
        a64Var.c = mrd.d("❌");
        a64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        a64Var.b = true;
        z54 z54Var = new z54();
        z54Var.a = d(true);
        ArrayList arrayList = a64Var.f;
        arrayList.add(z54Var);
        z54 z54Var2 = new z54();
        z54Var2.a = d(false);
        arrayList.add(z54Var2);
        return a64Var;
    }

    public static a64 b(int i) {
        a64 a64Var = new a64(i);
        a64Var.e = "🏠";
        a64Var.c = mrd.d("🏠");
        a64Var.d = TLRPC.ChatTheme.ofEmoticon(a64Var.e);
        z54 z54Var = new z54();
        z54Var.a = fqd.Q0("Blue");
        z54Var.e = 99;
        ArrayList arrayList = a64Var.f;
        arrayList.add(z54Var);
        z54 z54Var2 = new z54();
        z54Var2.a = fqd.Q0("Day");
        z54Var2.e = 9;
        arrayList.add(z54Var2);
        z54 z54Var3 = new z54();
        z54Var3.a = fqd.Q0("Night");
        z54Var3.e = 0;
        arrayList.add(z54Var3);
        z54 z54Var4 = new z54();
        z54Var4.a = fqd.Q0("Dark Blue");
        z54Var4.e = 0;
        arrayList.add(z54Var4);
        return a64Var;
    }

    public static a64 c(int i, TLRPC.TL_theme tL_theme) {
        a64 a64Var = new a64(i);
        String str = tL_theme.emoticon;
        a64Var.e = str;
        a64Var.c = new mrd(str, null);
        a64Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            z54 z54Var = new z54();
            z54Var.b = tL_theme;
            z54Var.d = i2;
            a64Var.f.add(z54Var);
        }
        return a64Var;
    }

    public static eqd d(boolean z) {
        eqd B0 = z ? fqd.J : fqd.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = fqd.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = fqd.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new eqd(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return fqd.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        return fqd.D0(i);
    }

    public static void p(int i, long j, ege egeVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            an.h3(new lq3(i, c1f.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new y92(egeVar, (byte) 1)));
        } else {
            ej2.e(i);
            ej2.s.b(new hv(j, (Object) new hw0(i, j, egeVar, wallPaper), (byte) 9));
        }
    }

    public static void r(eqd eqdVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        dqd dqdVar;
        if (eqdVar != null) {
            if (i < 0 || (sparseArray = eqdVar.e0) == null || !((dqdVar = (dqd) sparseArray.get(i)) == null || dqdVar.z)) {
                if (eqdVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (eqdVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (eqdVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (eqdVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (eqdVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, eqdVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return svd.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return c57.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        dqd dqdVar;
        SparseIntArray T0;
        int indexOfKey;
        eqd eqdVar;
        dqd dqdVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((z54) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        eqd j = j(i2);
        if (j == null) {
            int i3 = ((z54) arrayList.get(i2)).d;
            hx5 hx5Var = (hx5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((z54) arrayList.get(i2)).b;
            eqd Q0 = hx5Var != null ? fqd.Q0(fqd.p0(((z54) hx5Var).b(i3))) : fqd.Q0("Blue");
            if (Q0 != null) {
                eqd eqdVar2 = new eqd(Q0);
                if (hx5Var != null) {
                    z54 z54Var = (z54) hx5Var;
                    dqdVar2 = eqdVar2.c(z54Var.a(), z54Var.b(i3), tL_theme, i, true);
                } else {
                    dqdVar2 = null;
                }
                if (dqdVar2 != null) {
                    eqdVar2.u(dqdVar2.a);
                }
                dqdVar = dqdVar2;
                j = eqdVar2;
            }
            dqdVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                dqdVar = (dqd) sparseArray.get(((z54) arrayList.get(i2)).e);
            }
            dqdVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = fqd.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? fqd.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((z54) arrayList.get(i2)).g = strArr[0];
        if (dqdVar != null) {
            SparseIntArray clone = T0.clone();
            dqdVar.d(T0, clone);
            mrd mrdVar = this.c;
            if (mrdVar != null && !TextUtils.isEmpty(mrdVar.b) && (eqdVar = dqdVar.b) != null && eqdVar.b == null && !eqdVar.o()) {
                dqd.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = fqd.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((z54) arrayList.get(i2)).f = sparseIntArray3;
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
                lk4.g(e, true);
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
        return ((z54) this.f.get(i)).a();
    }

    public final eqd j(int i) {
        return ((z54) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper k(int i) {
        z54 z54Var = (z54) this.f.get(i);
        TLRPC.ThemeSettings b = z54Var.b(z54Var.d);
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
                ((z54) arrayList.get(i2)).h = f(g, fqd.la);
                ((z54) arrayList.get(i2)).i = f(g, fqd.lb);
                ((z54) arrayList.get(i2)).j = f(g, fqd.xi);
                ((z54) arrayList.get(i2)).k = g.get(fqd.ye, 0);
                ((z54) arrayList.get(i2)).l = g.get(fqd.ze, 0);
                ((z54) arrayList.get(i2)).m = g.get(fqd.Ae, 0);
                ((z54) arrayList.get(i2)).n = g.get(fqd.Be, 0);
                z54 z54Var = (z54) arrayList.get(i2);
                g.get(fqd.Ce, 0);
                z54Var.getClass();
                if (((z54) arrayList.get(i2)).a != null && ((z54) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((z54) arrayList.get(i2)).e >= 0 ? ((z54) arrayList.get(i2)).e : ((z54) arrayList.get(i2)).a.c0) == 99) {
                        ((z54) arrayList.get(i2)).k = -2368069;
                        ((z54) arrayList.get(i2)).l = -9722489;
                        ((z54) arrayList.get(i2)).m = -2762611;
                        ((z54) arrayList.get(i2)).n = -7817084;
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
            p(this.g, k.id, new y54(resultCallback, i2, (byte) 0), k);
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
        Bitmap bitmap = (Bitmap) ej2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = t9h.b("thumb_" + i2);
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
            mz5 c = mz5.c(gk4.y(document.thumbs, q28.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.c0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new d32((Object) resultCallback, i2, (byte) 5);
            lz5.z().J(imageReceiver, null);
        }
    }

    public a64(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public a64(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = mrd.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        z54 z54Var = new z54();
        z54Var.c = tL_chatThemeUniqueGift;
        z54Var.d = 0;
        arrayList.add(z54Var);
        z54 z54Var2 = new z54();
        z54Var2.c = tL_chatThemeUniqueGift;
        z54Var2.d = 1;
        arrayList.add(z54Var2);
    }
}
