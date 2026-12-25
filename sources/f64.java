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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f64 {
    public static final int[] h = {d7c.la, d7c.lb, d7c.xi, d7c.ye, d7c.ze, d7c.Ae, d7c.Be, d7c.Ce};
    public boolean a;
    public boolean b;
    public k8c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public f64(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new k8c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        e64 e64Var = new e64();
        e64Var.b = tL_theme;
        e64Var.d = 0;
        arrayList.add(e64Var);
        e64 e64Var2 = new e64();
        e64Var2.b = tL_theme;
        e64Var2.d = 1;
        arrayList.add(e64Var2);
    }

    public static f64 a(int i) {
        f64 f64Var = new f64(i);
        f64Var.e = "❌";
        f64Var.c = k8c.d("❌");
        f64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        f64Var.b = true;
        e64 e64Var = new e64();
        e64Var.a = d(true);
        ArrayList arrayList = f64Var.f;
        arrayList.add(e64Var);
        e64 e64Var2 = new e64();
        e64Var2.a = d(false);
        arrayList.add(e64Var2);
        return f64Var;
    }

    public static f64 b(int i) {
        f64 f64Var = new f64(i);
        f64Var.e = "🏠";
        f64Var.c = k8c.d("🏠");
        f64Var.d = TLRPC.ChatTheme.ofEmoticon(f64Var.e);
        e64 e64Var = new e64();
        e64Var.a = d7c.Q0("Blue");
        e64Var.e = 99;
        ArrayList arrayList = f64Var.f;
        arrayList.add(e64Var);
        e64 e64Var2 = new e64();
        e64Var2.a = d7c.Q0("Day");
        e64Var2.e = 9;
        arrayList.add(e64Var2);
        e64 e64Var3 = new e64();
        e64Var3.a = d7c.Q0("Night");
        e64Var3.e = 0;
        arrayList.add(e64Var3);
        e64 e64Var4 = new e64();
        e64Var4.a = d7c.Q0("Dark Blue");
        e64Var4.e = 0;
        arrayList.add(e64Var4);
        return f64Var;
    }

    public static f64 c(int i, TLRPC.TL_theme tL_theme) {
        f64 f64Var = new f64(i);
        String str = tL_theme.emoticon;
        f64Var.e = str;
        f64Var.c = new k8c(str, null);
        f64Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            e64 e64Var = new e64();
            e64Var.b = tL_theme;
            e64Var.d = i2;
            f64Var.f.add(e64Var);
        }
        return f64Var;
    }

    public static c7c d(boolean z) {
        c7c B0 = z ? d7c.J : d7c.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = d7c.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = d7c.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new c7c(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return d7c.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        return d7c.D0(i);
    }

    public static void p(int i, long j, cxc cxcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            cn.g3(new rq3(i, aid.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new ea2(cxcVar, (byte) 1)));
        } else {
            mj2.e(i);
            mj2.s.b(new jv(j, (Object) new lw0(i, j, cxcVar, wallPaper), (byte) 9));
        }
    }

    public static void r(c7c c7cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        b7c b7cVar;
        if (c7cVar != null) {
            if (i < 0 || (sparseArray = c7cVar.e0) == null || !((b7cVar = (b7c) sparseArray.get(i)) == null || b7cVar.z)) {
                if (c7cVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (c7cVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (c7cVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (c7cVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (c7cVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, c7cVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return qcc.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return i57.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        b7c b7cVar;
        SparseIntArray T0;
        int indexOfKey;
        c7c c7cVar;
        b7c b7cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((e64) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        c7c j = j(i2);
        if (j == null) {
            int i3 = ((e64) arrayList.get(i2)).d;
            ox5 ox5Var = (ox5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((e64) arrayList.get(i2)).b;
            c7c Q0 = ox5Var != null ? d7c.Q0(d7c.p0(((e64) ox5Var).b(i3))) : d7c.Q0("Blue");
            if (Q0 != null) {
                c7c c7cVar2 = new c7c(Q0);
                if (ox5Var != null) {
                    e64 e64Var = (e64) ox5Var;
                    b7cVar2 = c7cVar2.c(e64Var.a(), e64Var.b(i3), tL_theme, i, true);
                } else {
                    b7cVar2 = null;
                }
                if (b7cVar2 != null) {
                    c7cVar2.u(b7cVar2.a);
                }
                b7cVar = b7cVar2;
                j = c7cVar2;
            }
            b7cVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                b7cVar = (b7c) sparseArray.get(((e64) arrayList.get(i2)).e);
            }
            b7cVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = d7c.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? d7c.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((e64) arrayList.get(i2)).g = strArr[0];
        if (b7cVar != null) {
            SparseIntArray clone = T0.clone();
            b7cVar.d(T0, clone);
            k8c k8cVar = this.c;
            if (k8cVar != null && !TextUtils.isEmpty(k8cVar.b) && (c7cVar = b7cVar.b) != null && c7cVar.b == null && !c7cVar.o()) {
                b7c.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = d7c.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((e64) arrayList.get(i2)).f = sparseIntArray3;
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
                rk4.g(e, true);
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
        return ((e64) this.f.get(i)).a();
    }

    public final c7c j(int i) {
        return ((e64) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper k(int i) {
        e64 e64Var = (e64) this.f.get(i);
        TLRPC.ThemeSettings b = e64Var.b(e64Var.d);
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
                ((e64) arrayList.get(i2)).h = f(g, d7c.la);
                ((e64) arrayList.get(i2)).i = f(g, d7c.lb);
                ((e64) arrayList.get(i2)).j = f(g, d7c.xi);
                ((e64) arrayList.get(i2)).k = g.get(d7c.ye, 0);
                ((e64) arrayList.get(i2)).l = g.get(d7c.ze, 0);
                ((e64) arrayList.get(i2)).m = g.get(d7c.Ae, 0);
                ((e64) arrayList.get(i2)).n = g.get(d7c.Be, 0);
                e64 e64Var = (e64) arrayList.get(i2);
                g.get(d7c.Ce, 0);
                e64Var.getClass();
                if (((e64) arrayList.get(i2)).a != null && ((e64) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((e64) arrayList.get(i2)).e >= 0 ? ((e64) arrayList.get(i2)).e : ((e64) arrayList.get(i2)).a.c0) == 99) {
                        ((e64) arrayList.get(i2)).k = -2368069;
                        ((e64) arrayList.get(i2)).l = -9722489;
                        ((e64) arrayList.get(i2)).m = -2762611;
                        ((e64) arrayList.get(i2)).n = -7817084;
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
            p(this.g, k.id, new d64(resultCallback, i2, (byte) 0), k);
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
        Bitmap bitmap = (Bitmap) mj2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = kqf.b("thumb_" + i2);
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
            tz5 c = tz5.c(mk4.y(document.thumbs, v28.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.c0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new j32((Object) resultCallback, i2, (byte) 5);
            sz5.z().J(imageReceiver, null);
        }
    }

    public f64(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public f64(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = k8c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        e64 e64Var = new e64();
        e64Var.c = tL_chatThemeUniqueGift;
        e64Var.d = 0;
        arrayList.add(e64Var);
        e64 e64Var2 = new e64();
        e64Var2.c = tL_chatThemeUniqueGift;
        e64Var2.d = 1;
        arrayList.add(e64Var2);
    }
}
