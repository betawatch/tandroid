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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f24 {
    public static final int[] h = {eyb.la, eyb.lb, eyb.xi, eyb.ye, eyb.ze, eyb.Ae, eyb.Be, eyb.Ce};
    public boolean a;
    public boolean b;
    public lzb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public f24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new lzb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        e24 e24Var = new e24();
        e24Var.b = tL_theme;
        e24Var.d = 0;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.b = tL_theme;
        e24Var2.d = 1;
        arrayList.add(e24Var2);
    }

    public static f24 a(int i) {
        f24 f24Var = new f24(i);
        f24Var.e = "❌";
        f24Var.c = lzb.d("❌");
        f24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        f24Var.b = true;
        e24 e24Var = new e24();
        e24Var.a = d(true);
        ArrayList arrayList = f24Var.f;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.a = d(false);
        arrayList.add(e24Var2);
        return f24Var;
    }

    public static f24 b(int i) {
        f24 f24Var = new f24(i);
        f24Var.e = "🏠";
        f24Var.c = lzb.d("🏠");
        f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
        e24 e24Var = new e24();
        e24Var.a = eyb.O0("Blue");
        e24Var.e = 99;
        ArrayList arrayList = f24Var.f;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.a = eyb.O0("Day");
        e24Var2.e = 9;
        arrayList.add(e24Var2);
        e24 e24Var3 = new e24();
        e24Var3.a = eyb.O0("Night");
        e24Var3.e = 0;
        arrayList.add(e24Var3);
        e24 e24Var4 = new e24();
        e24Var4.a = eyb.O0("Dark Blue");
        e24Var4.e = 0;
        arrayList.add(e24Var4);
        return f24Var;
    }

    public static f24 c(int i, TLRPC.TL_theme tL_theme) {
        f24 f24Var = new f24(i);
        String str = tL_theme.emoticon;
        f24Var.e = str;
        f24Var.c = new lzb(str, null);
        f24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            e24 e24Var = new e24();
            e24Var.b = tL_theme;
            e24Var.d = i2;
            f24Var.f.add(e24Var);
        }
        return f24Var;
    }

    public static dyb d(boolean z) {
        dyb A0 = z ? eyb.J : eyb.A0();
        if (z != A0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            A0 = eyb.O0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (A0 == null) {
                A0 = eyb.O0(z ? "Dark Blue" : "Blue");
            }
        }
        return new dyb(A0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return eyb.C0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        return eyb.C0(i);
    }

    public static void o(int i, long j, zmc zmcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.f3(new zm3(i, l6d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new g82(zmcVar, (byte) 1)));
        } else {
            hh2.e(i);
            hh2.s.b(new hu(j, (Object) new zu0(i, j, zmcVar, wallPaper), (byte) 9));
        }
    }

    public static void q(dyb dybVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        cyb cybVar;
        if (dybVar != null) {
            if (i < 0 || (sparseArray = dybVar.b0) == null || !((cybVar = (cyb) sparseArray.get(i)) == null || cybVar.z)) {
                if (dybVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (dybVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (dybVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (dybVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (dybVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, dybVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return l3c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return qy6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        cyb cybVar;
        SparseIntArray R0;
        int indexOfKey;
        dyb dybVar;
        cyb cybVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((e24) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        dyb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((e24) arrayList.get(i2)).d;
            rr5 rr5Var = (rr5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((e24) arrayList.get(i2)).b;
            dyb O0 = rr5Var != null ? eyb.O0(eyb.o0(((e24) rr5Var).b(i4))) : eyb.O0("Blue");
            if (O0 != null) {
                dyb dybVar2 = new dyb(O0);
                if (rr5Var != null) {
                    e24 e24Var = (e24) rr5Var;
                    cybVar2 = dybVar2.c(e24Var.a(), e24Var.b(i4), tL_theme, i, true);
                } else {
                    cybVar2 = null;
                }
                if (cybVar2 != null) {
                    dybVar2.u(cybVar2.a);
                }
                cybVar = cybVar2;
                i3 = dybVar2;
            }
            cybVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                cybVar = (cyb) sparseArray.get(((e24) arrayList.get(i2)).e);
            }
            cybVar = null;
        }
        if (i3 == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            R0 = eyb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            R0 = str != null ? eyb.R0(null, str, strArr) : new SparseIntArray();
        }
        int i5 = 0;
        ((e24) arrayList.get(i2)).g = strArr[0];
        if (cybVar != null) {
            SparseIntArray clone = R0.clone();
            cybVar.d(R0, clone);
            lzb lzbVar = this.c;
            if (lzbVar != null && !TextUtils.isEmpty(lzbVar.b) && (dybVar = cybVar.b) != null && dybVar.b == null && !dybVar.o()) {
                cyb.g(clone);
            }
            R0 = clone;
        }
        SparseIntArray sparseIntArray2 = eyb.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((e24) arrayList.get(i2)).f = sparseIntArray3;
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
                cg4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final long h(int i) {
        return ((e24) this.f.get(i)).a();
    }

    public final dyb i(int i) {
        return ((e24) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        e24 e24Var = (e24) this.f.get(i);
        TLRPC.ThemeSettings b = e24Var.b(e24Var.d);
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
                ((e24) arrayList.get(i2)).h = f(g, eyb.la);
                ((e24) arrayList.get(i2)).i = f(g, eyb.lb);
                ((e24) arrayList.get(i2)).j = f(g, eyb.xi);
                ((e24) arrayList.get(i2)).k = g.get(eyb.ye, 0);
                ((e24) arrayList.get(i2)).l = g.get(eyb.ze, 0);
                ((e24) arrayList.get(i2)).m = g.get(eyb.Ae, 0);
                ((e24) arrayList.get(i2)).n = g.get(eyb.Be, 0);
                e24 e24Var = (e24) arrayList.get(i2);
                g.get(eyb.Ce, 0);
                e24Var.getClass();
                if (((e24) arrayList.get(i2)).a != null && ((e24) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((e24) arrayList.get(i2)).e >= 0 ? ((e24) arrayList.get(i2)).e : ((e24) arrayList.get(i2)).a.Z) == 99) {
                        ((e24) arrayList.get(i2)).k = -2368069;
                        ((e24) arrayList.get(i2)).l = -9722489;
                        ((e24) arrayList.get(i2)).m = -2762611;
                        ((e24) arrayList.get(i2)).n = -7817084;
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
            o(this.g, j.id, new d24(resultCallback, h2, (byte) 0), j);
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
            bitmap = ief.b("thumb_" + h2);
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
            tt5 c = tt5.c(xf4.x(document.thumbs, sv7.V1, false, null, false), j.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.A1 = false;
            imageReceiver.d0(c, "120_140", null, null, null, 1);
            imageReceiver.h1 = new m12((Object) resultCallback, h2, (byte) 5);
            st5.z().J(imageReceiver, null);
        }
    }

    public f24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public f24(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = lzb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        e24 e24Var = new e24();
        e24Var.c = tL_chatThemeUniqueGift;
        e24Var.d = 0;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.c = tL_chatThemeUniqueGift;
        e24Var2.d = 1;
        arrayList.add(e24Var2);
    }
}
