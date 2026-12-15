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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c24 {
    public static final int[] h = {vxb.la, vxb.lb, vxb.xi, vxb.ye, vxb.ze, vxb.Ae, vxb.Be, vxb.Ce};
    public boolean a;
    public boolean b;
    public czb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public c24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new czb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        b24 b24Var = new b24();
        b24Var.b = tL_theme;
        b24Var.d = 0;
        arrayList.add(b24Var);
        b24 b24Var2 = new b24();
        b24Var2.b = tL_theme;
        b24Var2.d = 1;
        arrayList.add(b24Var2);
    }

    public static c24 a(int i) {
        c24 c24Var = new c24(i);
        c24Var.e = "❌";
        c24Var.c = czb.d("❌");
        c24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        c24Var.b = true;
        b24 b24Var = new b24();
        b24Var.a = d(true);
        ArrayList arrayList = c24Var.f;
        arrayList.add(b24Var);
        b24 b24Var2 = new b24();
        b24Var2.a = d(false);
        arrayList.add(b24Var2);
        return c24Var;
    }

    public static c24 b(int i) {
        c24 c24Var = new c24(i);
        c24Var.e = "🏠";
        c24Var.c = czb.d("🏠");
        c24Var.d = TLRPC.ChatTheme.ofEmoticon(c24Var.e);
        b24 b24Var = new b24();
        b24Var.a = vxb.O0("Blue");
        b24Var.e = 99;
        ArrayList arrayList = c24Var.f;
        arrayList.add(b24Var);
        b24 b24Var2 = new b24();
        b24Var2.a = vxb.O0("Day");
        b24Var2.e = 9;
        arrayList.add(b24Var2);
        b24 b24Var3 = new b24();
        b24Var3.a = vxb.O0("Night");
        b24Var3.e = 0;
        arrayList.add(b24Var3);
        b24 b24Var4 = new b24();
        b24Var4.a = vxb.O0("Dark Blue");
        b24Var4.e = 0;
        arrayList.add(b24Var4);
        return c24Var;
    }

    public static c24 c(int i, TLRPC.TL_theme tL_theme) {
        c24 c24Var = new c24(i);
        String str = tL_theme.emoticon;
        c24Var.e = str;
        c24Var.c = new czb(str, null);
        c24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            b24 b24Var = new b24();
            b24Var.b = tL_theme;
            b24Var.d = i2;
            c24Var.f.add(b24Var);
        }
        return c24Var;
    }

    public static uxb d(boolean z) {
        uxb A0 = z ? vxb.J : vxb.A0();
        if (z != A0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            A0 = vxb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (A0 == null) {
                A0 = vxb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new uxb(A0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return vxb.C0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return vxb.C0(i);
    }

    public static void o(int i, long j, qmc qmcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.f3(new zm3(i, z5d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new g82(qmcVar, (byte) 1)));
        } else {
            hh2.e(i);
            hh2.s.b(new hu(j, (Object) new zu0(i, j, qmcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(uxb uxbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        txb txbVar;
        if (uxbVar != null) {
            if (i < 0 || (sparseArray = uxbVar.b0) == null || !((txbVar = (txb) sparseArray.get(i)) == null || txbVar.z)) {
                if (uxbVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (uxbVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (uxbVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (uxbVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (uxbVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, uxbVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return b3c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return my6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        txb txbVar;
        SparseIntArray R0;
        int indexOfKey;
        uxb uxbVar;
        txb txbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((b24) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        uxb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((b24) arrayList.get(i2)).d;
            or5 or5Var = (or5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((b24) arrayList.get(i2)).b;
            uxb O0 = or5Var != null ? vxb.O0(vxb.o0(((b24) or5Var).b(i4))) : vxb.O0("Blue");
            if (O0 != null) {
                uxb uxbVar2 = new uxb(O0);
                if (or5Var != null) {
                    b24 b24Var = (b24) or5Var;
                    txbVar2 = uxbVar2.c(b24Var.a(), b24Var.b(i4), tL_theme, i, true);
                } else {
                    txbVar2 = null;
                }
                if (txbVar2 != null) {
                    uxbVar2.u(txbVar2.a);
                }
                txbVar = txbVar2;
                i3 = uxbVar2;
            }
            txbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                txbVar = (txb) sparseArray.get(((b24) arrayList.get(i2)).e);
            }
            txbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = vxb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? vxb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((b24) arrayList.get(i2)).g = strArr[0];
        if (txbVar != null) {
            SparseIntArray clone = R0.clone();
            txbVar.d(R0, clone);
            czb czbVar = this.c;
            if (czbVar != null && !TextUtils.isEmpty(czbVar.b) && (uxbVar = txbVar.b) != null && uxbVar.b == null && !uxbVar.o()) {
                txb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = vxb.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((b24) arrayList.get(i2)).f = sparseIntArray3;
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
                zf4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((b24) this.f.get(i)).a();
    }

    public final uxb i(int i) {
        return ((b24) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        b24 b24Var = (b24) this.f.get(i);
        TLRPC.ThemeSettings b = b24Var.b(b24Var.d);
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
                ((b24) arrayList.get(i2)).h = f(g, vxb.la);
                ((b24) arrayList.get(i2)).i = f(g, vxb.lb);
                ((b24) arrayList.get(i2)).j = f(g, vxb.xi);
                ((b24) arrayList.get(i2)).k = g.get(vxb.ye, 0);
                ((b24) arrayList.get(i2)).l = g.get(vxb.ze, 0);
                ((b24) arrayList.get(i2)).m = g.get(vxb.Ae, 0);
                ((b24) arrayList.get(i2)).n = g.get(vxb.Be, 0);
                b24 b24Var = (b24) arrayList.get(i2);
                g.get(vxb.Ce, 0);
                b24Var.getClass();
                if (((b24) arrayList.get(i2)).a != null && ((b24) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((b24) arrayList.get(i2)).e >= 0 ? ((b24) arrayList.get(i2)).e : ((b24) arrayList.get(i2)).a.Z) == 99) {
                        ((b24) arrayList.get(i2)).k = -2368069;
                        ((b24) arrayList.get(i2)).l = -9722489;
                        ((b24) arrayList.get(i2)).m = -2762611;
                        ((b24) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new a24(resultCallback, h2, (byte) 0), j);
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
            bitmap = wdf.b("thumb_" + h2);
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
            qt5 c = qt5.c(uf4.x(document.thumbs, ov7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new m12((Object) resultCallback, h2, (byte) 5);
            pt5.z().J(imageReceiver, null);
        }
    }

    public c24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public c24(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = czb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        b24 b24Var = new b24();
        b24Var.c = tL_chatThemeUniqueGift;
        b24Var.d = 0;
        arrayList.add(b24Var);
        b24 b24Var2 = new b24();
        b24Var2.c = tL_chatThemeUniqueGift;
        b24Var2.d = 1;
        arrayList.add(b24Var2);
    }
}
