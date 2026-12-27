// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fmd {
    public final boolean a;
    public sh8 d;
    public sh8 f;
    public sh8 h;
    public int[] j;
    public int[] l;
    public dmd[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ pmd x;
    public int b = TLObject.FLAG_31;
    public int c = TLObject.FLAG_31;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final lmd v = new lmd(0);
    public final lmd w = new lmd(-100000);

    public fmd(pmd pmdVar, boolean z) {
        this.x = pmdVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, jmd jmdVar, lmd lmdVar, boolean z) {
        if (jmdVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((dmd) obj).a.equals(jmdVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new dmd(jmdVar, lmdVar));
        }
    }

    public static boolean m(int[] iArr, dmd dmdVar) {
        if (!dmdVar.c) {
            return false;
        }
        jmd jmdVar = dmdVar.a;
        int i = jmdVar.a;
        int i2 = jmdVar.b;
        int i3 = iArr[i] + dmdVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(sh8 sh8Var, boolean z) {
        for (lmd lmdVar : (lmd[]) ((Object[]) sh8Var.d)) {
            lmdVar.a = TLObject.FLAG_31;
        }
        gmd[] gmdVarArr = (gmd[]) ((Object[]) f().d);
        for (int i = 0; i < gmdVarArr.length; i++) {
            int d = gmdVarArr[i].d(z);
            lmd lmdVar2 = (lmd) ((Object[]) sh8Var.d)[((int[]) sh8Var.b)[i]];
            int i2 = lmdVar2.a;
            if (!z) {
                d = -d;
            }
            lmdVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        pmd pmdVar = this.x;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            imd e = pmdVar.e(i);
            kmd kmdVar = e.a;
            boolean z2 = this.a;
            jmd jmdVar = (z2 ? kmdVar.b : kmdVar.a).b;
            int i2 = z ? jmdVar.a : jmdVar.b;
            iArr[i2] = Math.max(iArr[i2], pmdVar.g(e, z2, z));
        }
    }

    public final sh8 c(boolean z) {
        jmd jmdVar;
        emd emdVar = new emd(jmd.class, lmd.class);
        mmd[] mmdVarArr = (mmd[]) ((Object[]) f().c);
        int length = mmdVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                jmdVar = mmdVarArr[i].b;
            } else {
                jmd jmdVar2 = mmdVarArr[i].b;
                jmdVar = new jmd(jmdVar2.b, jmdVar2.a);
            }
            lmd lmdVar = new lmd();
            lmdVar.a = TLObject.FLAG_31;
            emdVar.add(Pair.create(jmdVar, lmdVar));
        }
        return emdVar.c();
    }

    public final dmd[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            sh8 sh8Var = this.f;
            if (sh8Var == null) {
                sh8Var = c(true);
                this.f = sh8Var;
            }
            if (!this.g) {
                a(sh8Var, true);
                this.g = true;
            }
            sh8 sh8Var2 = this.f;
            int i = 0;
            while (true) {
                jmd[] jmdVarArr = (jmd[]) ((Object[]) sh8Var2.c);
                if (i >= jmdVarArr.length) {
                    break;
                }
                j(arrayList, jmdVarArr[i], ((lmd[]) ((Object[]) sh8Var2.d))[i], false);
                i++;
            }
            sh8 sh8Var3 = this.h;
            if (sh8Var3 == null) {
                sh8Var3 = c(false);
                this.h = sh8Var3;
            }
            if (!this.i) {
                a(sh8Var3, false);
                this.i = true;
            }
            sh8 sh8Var4 = this.h;
            int i2 = 0;
            while (true) {
                jmd[] jmdVarArr2 = (jmd[]) ((Object[]) sh8Var4.c);
                if (i2 >= jmdVarArr2.length) {
                    break;
                }
                j(arrayList2, jmdVarArr2[i2], ((lmd[]) ((Object[]) sh8Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new jmd(i3, i4), new lmd(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new jmd(0, e), this.v, false);
            j(arrayList2, new jmd(e, 0), this.w, false);
            dmd[] q = q(arrayList);
            dmd[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(dmd[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (dmd[]) objArr;
        }
        if (!this.o) {
            sh8 sh8Var5 = this.f;
            if (sh8Var5 == null) {
                sh8Var5 = c(true);
                this.f = sh8Var5;
            }
            if (!this.g) {
                a(sh8Var5, true);
                this.g = true;
            }
            sh8 sh8Var6 = this.h;
            if (sh8Var6 == null) {
                sh8Var6 = c(false);
                this.h = sh8Var6;
            }
            if (!this.i) {
                a(sh8Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        pmd.h("Table grid count out of bounds");
        throw null;
    }

    public final sh8 f() {
        mmd mmdVar;
        int i;
        Object cmdVar;
        sh8 sh8Var = this.d;
        boolean z = this.a;
        pmd pmdVar = this.x;
        if (sh8Var == null) {
            emd emdVar = new emd(mmd.class, gmd.class);
            int childCount = pmdVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                kmd kmdVar = pmdVar.e(i2).a;
                mmd mmdVar2 = z ? kmdVar.b : kmdVar.a;
                mmd mmdVar3 = mmd.e;
                switch (mmdVar2.a(z).a) {
                    case 3:
                        cmdVar = new cmd();
                        break;
                    default:
                        cmdVar = new gmd();
                        break;
                }
                emdVar.add(Pair.create(mmdVar2, cmdVar));
            }
            sh8Var = emdVar.c();
            this.d = sh8Var;
        }
        if (!this.e) {
            for (gmd gmdVar : (gmd[]) ((Object[]) sh8Var.d)) {
                gmdVar.c();
            }
            int childCount2 = pmdVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                imd e = pmdVar.e(i3);
                kmd kmdVar2 = e.a;
                if (z) {
                    mmdVar = kmdVar2.b;
                    i = e.k;
                } else {
                    mmdVar = kmdVar2.a;
                    i = e.l;
                }
                int f = pmdVar.f(e, z, false) + pmdVar.f(e, z, true) + i;
                float f2 = mmdVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                sh8 sh8Var2 = this.d;
                gmd gmdVar2 = (gmd) ((Object[]) sh8Var2.d)[((int[]) sh8Var2.b)[i3]];
                gmdVar2.c &= (mmdVar.c == pmd.a0 && f2 == 0.0f) ? 0 : 2;
                int a = mmdVar.a(z).a(e, i4);
                gmdVar2.b(a, i4 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        boolean z;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            pmd pmdVar = this.x;
            if (!z2) {
                int childCount = pmdVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    kmd kmdVar = pmdVar.e(i).a;
                    if ((z3 ? kmdVar.b : kmdVar.a).d != 0.0f) {
                        z = true;
                        break;
                    }
                    i++;
                }
                this.r = z;
                this.s = true;
            }
            if (this.r) {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[pmdVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (pmdVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = pmdVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        kmd kmdVar2 = pmdVar.e(i2).a;
                        f += (z3 ? kmdVar2.b : kmdVar2.a).d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            } else {
                p(d(), iArr, true);
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        int i = this.c;
        int i2 = TLObject.FLAG_31;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        pmd pmdVar = this.x;
        int childCount = pmdVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            kmd kmdVar = pmdVar.e(i4).a;
            jmd jmdVar = (this.a ? kmdVar.b : kmdVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, jmdVar.a), jmdVar.b), jmdVar.a());
        }
        if (i3 != -1) {
            i2 = i3;
        }
        int max = Math.max(0, i2);
        this.c = max;
        return max;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        lmd lmdVar = this.w;
        lmd lmdVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            lmdVar2.a = 0;
            lmdVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            lmdVar2.a = 0;
            lmdVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        lmdVar2.a = size;
        lmdVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = TLObject.FLAG_31;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        if (i == Integer.MIN_VALUE || i >= h()) {
            this.b = i;
        } else {
            pmd.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        pmd pmdVar = this.x;
        int childCount = pmdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            kmd kmdVar = pmdVar.e(i2).a;
            float f2 = (this.a ? kmdVar.b : kmdVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(dmd[] dmdVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < dmdVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (dmd dmdVar : dmdVarArr) {
                    z2 |= m(iArr, dmdVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[dmdVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = dmdVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, dmdVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= dmdVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    dmd dmdVar2 = dmdVarArr[i5];
                    jmd jmdVar = dmdVar2.a;
                    if (jmdVar.a >= jmdVar.b) {
                        dmdVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final dmd[] q(ArrayList arrayList) {
        wx6 wx6Var = new wx6(this, (dmd[]) arrayList.toArray(new dmd[0]));
        int length = ((dmd[][]) wx6Var.d).length;
        for (int i = 0; i < length; i++) {
            wx6Var.B(i);
        }
        return (dmd[]) wx6Var.c;
    }
}
