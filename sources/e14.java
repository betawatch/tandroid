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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e14 {
    public static final int[] h = {ave.la, ave.lb, ave.xi, ave.ye, ave.ze, ave.Ae, ave.Be, ave.Ce};
    public boolean a;
    public boolean b;
    public gwe c;
    public dtb d;
    public String e;
    public final ArrayList f;
    public final int g;

    public e14(int i, c1d c1dVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = c1dVar.emoticon;
        this.e = str;
        this.c = new gwe(str, null);
        this.d = jbi.a(str);
        d14 d14Var = new d14();
        d14Var.b = c1dVar;
        d14Var.d = 0;
        arrayList.add(d14Var);
        d14 d14Var2 = new d14();
        d14Var2.b = c1dVar;
        d14Var2.d = 1;
        arrayList.add(d14Var2);
    }

    public static e14 a(int i) {
        e14 e14Var = new e14(i);
        e14Var.e = "❌";
        e14Var.c = gwe.d("❌");
        e14Var.d = jbi.a("❌");
        e14Var.b = true;
        d14 d14Var = new d14();
        d14Var.a = d(true);
        ArrayList arrayList = e14Var.f;
        arrayList.add(d14Var);
        d14 d14Var2 = new d14();
        d14Var2.a = d(false);
        arrayList.add(d14Var2);
        return e14Var;
    }

    public static e14 b(int i) {
        e14 e14Var = new e14(i);
        e14Var.e = "🏠";
        e14Var.c = gwe.d("🏠");
        e14Var.d = jbi.a(e14Var.e);
        d14 d14Var = new d14();
        d14Var.a = ave.Q0("Blue");
        d14Var.e = 99;
        ArrayList arrayList = e14Var.f;
        arrayList.add(d14Var);
        d14 d14Var2 = new d14();
        d14Var2.a = ave.Q0("Day");
        d14Var2.e = 9;
        arrayList.add(d14Var2);
        d14 d14Var3 = new d14();
        d14Var3.a = ave.Q0("Night");
        d14Var3.e = 0;
        arrayList.add(d14Var3);
        d14 d14Var4 = new d14();
        d14Var4.a = ave.Q0("Dark Blue");
        d14Var4.e = 0;
        arrayList.add(d14Var4);
        return e14Var;
    }

    public static e14 c(int i, c1d c1dVar) {
        e14 e14Var = new e14(i);
        String str = c1dVar.emoticon;
        e14Var.e = str;
        e14Var.c = new gwe(str, null);
        e14Var.d = jbi.a(str);
        for (int i2 = 0; i2 < c1dVar.settings.size(); i2++) {
            d14 d14Var = new d14();
            d14Var.b = c1dVar;
            d14Var.d = i2;
            e14Var.f.add(d14Var);
        }
        return e14Var;
    }

    public static zue d(boolean z) {
        zue B0 = z ? ave.J : ave.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = ave.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = ave.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new zue(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return ave.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        return ave.D0(i);
    }

    public static void p(int i, long j, ibd ibdVar, yjf yjfVar) {
        if (ibdVar.pattern) {
            pm.h3(new wl3(i, q4g.b(ibdVar), !TextUtils.isEmpty(ibdVar.slug), ibdVar, new v62(yjfVar, (byte) 1)));
        } else {
            gf2.e(i);
            gf2.s.b(new uu(j, (Object) new wu0(i, j, ibdVar, yjfVar), (byte) 9));
        }
    }

    public static void r(zue zueVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        yue yueVar;
        if (zueVar != null) {
            if (i < 0 || (sparseArray = zueVar.e0) == null || !((yueVar = (yue) sparseArray.get(i)) == null || yueVar.z)) {
                if (zueVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (zueVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (zueVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (zueVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (zueVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, zueVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final TLRPC.Document e() {
        dtb dtbVar = this.d;
        if (dtbVar instanceof ftb) {
            return d0f.e(((ftb) dtbVar).gift);
        }
        if (dtbVar instanceof etb) {
            return cw6.e0(this.g).W(((etb) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        yue yueVar;
        SparseIntArray T0;
        int indexOfKey;
        zue zueVar;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((d14) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        zue j = j(i2);
        if (j == null) {
            int i3 = ((d14) arrayList.get(i2)).d;
            d14 d14Var = (d14) arrayList.get(i2);
            c1d c1dVar = ((d14) arrayList.get(i2)).b;
            zue Q0 = d14Var != null ? ave.Q0(ave.p0(d14Var.b(i3))) : ave.Q0("Blue");
            if (Q0 != null) {
                zue zueVar2 = new zue(Q0);
                yue c = d14Var != null ? zueVar2.c(d14Var.a(), d14Var.b(i3), c1dVar, i, true) : null;
                if (c != null) {
                    zueVar2.u(c.a);
                }
                yueVar = c;
                j = zueVar2;
            }
            yueVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                yueVar = (yue) sparseArray.get(((d14) arrayList.get(i2)).e);
            }
            yueVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = ave.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? ave.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((d14) arrayList.get(i2)).g = strArr[0];
        if (yueVar != null) {
            SparseIntArray clone = T0.clone();
            yueVar.d(T0, clone);
            gwe gweVar = this.c;
            if (gweVar != null && !TextUtils.isEmpty(gweVar.b) && (zueVar = yueVar.b) != null && zueVar.b == null && !zueVar.o()) {
                yue.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = ave.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((d14) arrayList.get(i2)).f = sparseIntArray3;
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
                qe4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final nxc h() {
        dtb dtbVar = this.d;
        if (!(dtbVar instanceof ftb)) {
            return null;
        }
        fwc fwcVar = ((ftb) dtbVar).gift;
        if (fwcVar instanceof nxc) {
            return (nxc) fwcVar;
        }
        return null;
    }

    public final long i(int i) {
        return ((d14) this.f.get(i)).a();
    }

    public final zue j(int i) {
        return ((d14) this.f.get(i)).a;
    }

    public final ibd k(int i) {
        d14 d14Var = (d14) this.f.get(i);
        d1d b = d14Var.b(d14Var.d);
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
                ((d14) arrayList.get(i2)).h = f(g, ave.la);
                ((d14) arrayList.get(i2)).i = f(g, ave.lb);
                ((d14) arrayList.get(i2)).j = f(g, ave.xi);
                ((d14) arrayList.get(i2)).k = g.get(ave.ye, 0);
                ((d14) arrayList.get(i2)).l = g.get(ave.ze, 0);
                ((d14) arrayList.get(i2)).m = g.get(ave.Ae, 0);
                ((d14) arrayList.get(i2)).n = g.get(ave.Be, 0);
                d14 d14Var = (d14) arrayList.get(i2);
                g.get(ave.Ce, 0);
                d14Var.getClass();
                if (((d14) arrayList.get(i2)).a != null && ((d14) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((d14) arrayList.get(i2)).e >= 0 ? ((d14) arrayList.get(i2)).e : ((d14) arrayList.get(i2)).a.c0) == 99) {
                        ((d14) arrayList.get(i2)).k = -2368069;
                        ((d14) arrayList.get(i2)).l = -9722489;
                        ((d14) arrayList.get(i2)).m = -2762611;
                        ((d14) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        ibd k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long i2 = i(i);
            p(this.g, k.id, k, new c14(resultCallback, i2, (byte) 0));
        }
    }

    public final void q(int i, ResultCallback resultCallback) {
        ibd k = k(i);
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
        Bitmap bitmap = (Bitmap) gf2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = wei.b("thumb_" + i2);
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
            tq5 d = tq5.d(le4.y(document.thumbs, ws7.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.b0(d, "120_140", null, null, null, 1);
            imageReceiver.k1 = new g02((Object) resultCallback, i2, (byte) 5);
            sq5.z().J(imageReceiver, null);
        }
    }

    public e14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public e14(int i, ftb ftbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = ftbVar.gift.slug;
        this.c = gwe.c(ftbVar);
        this.d = ftbVar;
        d14 d14Var = new d14();
        d14Var.c = ftbVar;
        d14Var.d = 0;
        arrayList.add(d14Var);
        d14 d14Var2 = new d14();
        d14Var2.c = ftbVar;
        d14Var2.d = 1;
        arrayList.add(d14Var2);
    }
}
