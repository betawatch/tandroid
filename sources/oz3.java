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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oz3 {
    public static final int[] h = {eve.la, eve.lb, eve.xi, eve.ye, eve.ze, eve.Ae, eve.Be, eve.Ce};
    public boolean a;
    public boolean b;
    public kwe c;
    public job d;
    public String e;
    public final ArrayList f;
    public final int g;

    public oz3(int i, i1d i1dVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = i1dVar.emoticon;
        this.e = str;
        this.c = new kwe(str, null);
        this.d = eci.a(str);
        nz3 nz3Var = new nz3();
        nz3Var.b = i1dVar;
        nz3Var.d = 0;
        arrayList.add(nz3Var);
        nz3 nz3Var2 = new nz3();
        nz3Var2.b = i1dVar;
        nz3Var2.d = 1;
        arrayList.add(nz3Var2);
    }

    public static oz3 a(int i) {
        oz3 oz3Var = new oz3(i);
        oz3Var.e = "❌";
        oz3Var.c = kwe.d("❌");
        oz3Var.d = eci.a("❌");
        oz3Var.b = true;
        nz3 nz3Var = new nz3();
        nz3Var.a = d(true);
        ArrayList arrayList = oz3Var.f;
        arrayList.add(nz3Var);
        nz3 nz3Var2 = new nz3();
        nz3Var2.a = d(false);
        arrayList.add(nz3Var2);
        return oz3Var;
    }

    public static oz3 b(int i) {
        oz3 oz3Var = new oz3(i);
        oz3Var.e = "🏠";
        oz3Var.c = kwe.d("🏠");
        oz3Var.d = eci.a(oz3Var.e);
        nz3 nz3Var = new nz3();
        nz3Var.a = eve.Q0("Blue");
        nz3Var.e = 99;
        ArrayList arrayList = oz3Var.f;
        arrayList.add(nz3Var);
        nz3 nz3Var2 = new nz3();
        nz3Var2.a = eve.Q0("Day");
        nz3Var2.e = 9;
        arrayList.add(nz3Var2);
        nz3 nz3Var3 = new nz3();
        nz3Var3.a = eve.Q0("Night");
        nz3Var3.e = 0;
        arrayList.add(nz3Var3);
        nz3 nz3Var4 = new nz3();
        nz3Var4.a = eve.Q0("Dark Blue");
        nz3Var4.e = 0;
        arrayList.add(nz3Var4);
        return oz3Var;
    }

    public static oz3 c(int i, i1d i1dVar) {
        oz3 oz3Var = new oz3(i);
        String str = i1dVar.emoticon;
        oz3Var.e = str;
        oz3Var.c = new kwe(str, null);
        oz3Var.d = eci.a(str);
        for (int i2 = 0; i2 < i1dVar.settings.size(); i2++) {
            nz3 nz3Var = new nz3();
            nz3Var.b = i1dVar;
            nz3Var.d = i2;
            oz3Var.f.add(nz3Var);
        }
        return oz3Var;
    }

    public static dve d(boolean z) {
        dve B0 = z ? eve.J : eve.B0();
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            B0 = eve.Q0(z ? sharedPreferences.getString("lastDarkTheme", "Dark Blue") : sharedPreferences.getString("lastDayTheme", "Blue"));
            if (B0 == null) {
                B0 = eve.Q0(z ? "Dark Blue" : "Blue");
            }
        }
        return new dve(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return eve.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        return eve.D0(i);
    }

    public static void p(int i, long j, mbd mbdVar, xjf xjfVar) {
        if (mbdVar.pattern) {
            pm.h3(new qk3(i, n4g.b(mbdVar), !TextUtils.isEmpty(mbdVar.slug), mbdVar, new h62(xjfVar, (byte) 1)));
        } else {
            le2.e(i);
            le2.s.b(new uu(j, (Object) new tu0(i, j, mbdVar, xjfVar), (byte) 9));
        }
    }

    public static void r(dve dveVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        cve cveVar;
        if (dveVar != null) {
            if (i < 0 || (sparseArray = dveVar.e0) == null || !((cveVar = (cve) sparseArray.get(i)) == null || cveVar.z)) {
                if (dveVar.k().equals("Blue") && i == 99) {
                    return;
                }
                if (dveVar.k().equals("Day") && i == 9) {
                    return;
                }
                if (dveVar.k().equals("Night") && i == 0) {
                    return;
                }
                if (dveVar.k().equals("Dark Blue") && i == 0) {
                    return;
                }
                if (dveVar.o()) {
                    str = "lastDarkCustomTheme";
                    str2 = "lastDarkCustomThemeAccentId";
                } else {
                    str = "lastDayCustomTheme";
                    str2 = "lastDayCustomThemeAccentId";
                }
                a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, dveVar.k()).putInt(str2, i).apply();
            }
        }
    }

    public final dsb e() {
        job jobVar = this.d;
        if (jobVar instanceof lob) {
            return dj0.n(((lob) jobVar).gift);
        }
        if (jobVar instanceof kob) {
            return ut6.e0(this.g).W(((kob) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        cve cveVar;
        SparseIntArray T0;
        int indexOfKey;
        dve dveVar;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray = ((nz3) arrayList.get(i2)).f;
        if (sparseIntArray != null) {
            return sparseIntArray;
        }
        dve j = j(i2);
        if (j == null) {
            int i3 = ((nz3) arrayList.get(i2)).d;
            nz3 nz3Var = (nz3) arrayList.get(i2);
            i1d i1dVar = ((nz3) arrayList.get(i2)).b;
            dve Q0 = nz3Var != null ? eve.Q0(eve.p0(nz3Var.b(i3))) : eve.Q0("Blue");
            if (Q0 != null) {
                dve dveVar2 = new dve(Q0);
                cve c = nz3Var != null ? dveVar2.c(nz3Var.a(), nz3Var.b(i3), i1dVar, i, true) : null;
                if (c != null) {
                    dveVar2.u(c.a);
                }
                cveVar = c;
                j = dveVar2;
            }
            cveVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                cveVar = (cve) sparseArray.get(((nz3) arrayList.get(i2)).e);
            }
            cveVar = null;
        }
        if (j == null) {
            return sparseIntArray;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            T0 = eve.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            T0 = str != null ? eve.T0(null, str, strArr) : new SparseIntArray();
        }
        int i4 = 0;
        ((nz3) arrayList.get(i2)).g = strArr[0];
        if (cveVar != null) {
            SparseIntArray clone = T0.clone();
            cveVar.d(T0, clone);
            kwe kweVar = this.c;
            if (kweVar != null && !TextUtils.isEmpty(kweVar.b) && (dveVar = cveVar.b) != null && dveVar.b == null && !dveVar.o()) {
                cve.g(clone);
            }
            T0 = clone;
        }
        SparseIntArray sparseIntArray2 = eve.am;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        ((nz3) arrayList.get(i2)).f = sparseIntArray3;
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
                xc4.g(e, true);
                return sparseIntArray3;
            }
        }
    }

    public final kxc h() {
        job jobVar = this.d;
        if (!(jobVar instanceof lob)) {
            return null;
        }
        cwc cwcVar = ((lob) jobVar).gift;
        if (cwcVar instanceof kxc) {
            return (kxc) cwcVar;
        }
        return null;
    }

    public final long i(int i) {
        return ((nz3) this.f.get(i)).a();
    }

    public final dve j(int i) {
        return ((nz3) this.f.get(i)).a;
    }

    public final mbd k(int i) {
        nz3 nz3Var = (nz3) this.f.get(i);
        j1d b = nz3Var.b(nz3Var.d);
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
                ((nz3) arrayList.get(i2)).h = f(g, eve.la);
                ((nz3) arrayList.get(i2)).i = f(g, eve.lb);
                ((nz3) arrayList.get(i2)).j = f(g, eve.xi);
                ((nz3) arrayList.get(i2)).k = g.get(eve.ye, 0);
                ((nz3) arrayList.get(i2)).l = g.get(eve.ze, 0);
                ((nz3) arrayList.get(i2)).m = g.get(eve.Ae, 0);
                ((nz3) arrayList.get(i2)).n = g.get(eve.Be, 0);
                nz3 nz3Var = (nz3) arrayList.get(i2);
                g.get(eve.Ce, 0);
                nz3Var.getClass();
                if (((nz3) arrayList.get(i2)).a != null && ((nz3) arrayList.get(i2)).a.k().equals("Blue")) {
                    if ((((nz3) arrayList.get(i2)).e >= 0 ? ((nz3) arrayList.get(i2)).e : ((nz3) arrayList.get(i2)).a.c0) == 99) {
                        ((nz3) arrayList.get(i2)).k = -2368069;
                        ((nz3) arrayList.get(i2)).l = -9722489;
                        ((nz3) arrayList.get(i2)).m = -2762611;
                        ((nz3) arrayList.get(i2)).n = -7817084;
                    }
                }
            }
            i2++;
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        mbd k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
            }
        } else {
            long i2 = i(i);
            p(this.g, k.id, k, new mz3(resultCallback, i2, (byte) 0));
        }
    }

    public final void q(int i, ResultCallback resultCallback) {
        mbd k = k(i);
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
        Bitmap bitmap = (Bitmap) le2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = nfi.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        dsb dsbVar = k.document;
        if (dsbVar == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
            }
        } else {
            vo5 c = vo5.c(sc4.y(dsbVar.thumbs, jq7.V1, false, null, false), k.document);
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.C1 = false;
            imageReceiver.b0(c, "120_140", null, null, null, 1);
            imageReceiver.k1 = new tz1((Object) resultCallback, i2, (byte) 5);
            uo5.z().J(imageReceiver, null);
        }
    }

    public oz3(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public oz3(int i, lob lobVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = lobVar.gift.slug;
        this.c = kwe.c(lobVar);
        this.d = lobVar;
        nz3 nz3Var = new nz3();
        nz3Var.c = lobVar;
        nz3Var.d = 0;
        arrayList.add(nz3Var);
        nz3 nz3Var2 = new nz3();
        nz3Var2.c = lobVar;
        nz3Var2.d = 1;
        arrayList.add(nz3Var2);
    }
}
