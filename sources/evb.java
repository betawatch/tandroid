// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class evb {
    public final boolean a;
    public on9 d;
    public on9 f;
    public on9 h;
    public int[] j;
    public int[] l;
    public cvb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ ovb x;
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
    public final kvb v = new kvb(0);
    public final kvb w = new kvb(-100000);

    public evb(ovb ovbVar, boolean z) {
        this.x = ovbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, ivb ivbVar, kvb kvbVar, boolean z) {
        if (ivbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((cvb) obj).a.equals(ivbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new cvb(ivbVar, kvbVar));
        }
    }

    public static boolean m(int[] iArr, cvb cvbVar) {
        if (!cvbVar.c) {
            return false;
        }
        ivb ivbVar = cvbVar.a;
        int i = ivbVar.a;
        int i2 = ivbVar.b;
        int i3 = iArr[i] + cvbVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(on9 on9Var, boolean z) {
        for (kvb kvbVar : (kvb[]) ((Object[]) on9Var.d)) {
            kvbVar.a = TLObject.FLAG_31;
        }
        fvb[] fvbVarArr = (fvb[]) ((Object[]) f().d);
        for (int i = 0; i < fvbVarArr.length; i++) {
            int d = fvbVarArr[i].d(z);
            kvb kvbVar2 = (kvb) ((Object[]) on9Var.d)[((int[]) on9Var.b)[i]];
            int i2 = kvbVar2.a;
            if (!z) {
                d = -d;
            }
            kvbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        ovb ovbVar = this.x;
        int childCount = ovbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hvb e = ovbVar.e(i);
            jvb jvbVar = e.a;
            boolean z2 = this.a;
            ivb ivbVar = (z2 ? jvbVar.b : jvbVar.a).b;
            int i2 = z ? ivbVar.a : ivbVar.b;
            iArr[i2] = Math.max(iArr[i2], ovbVar.g(e, z2, z));
        }
    }

    public final on9 c(boolean z) {
        ivb ivbVar;
        dvb dvbVar = new dvb(ivb.class, kvb.class);
        lvb[] lvbVarArr = (lvb[]) ((Object[]) f().c);
        int length = lvbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                ivbVar = lvbVarArr[i].b;
            } else {
                ivb ivbVar2 = lvbVarArr[i].b;
                ivbVar = new ivb(ivbVar2.b, ivbVar2.a);
            }
            kvb kvbVar = new kvb();
            kvbVar.a = TLObject.FLAG_31;
            dvbVar.add(Pair.create(ivbVar, kvbVar));
        }
        return dvbVar.c();
    }

    public final cvb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            on9 on9Var = this.f;
            if (on9Var == null) {
                on9Var = c(true);
                this.f = on9Var;
            }
            if (!this.g) {
                a(on9Var, true);
                this.g = true;
            }
            on9 on9Var2 = this.f;
            int i = 0;
            while (true) {
                ivb[] ivbVarArr = (ivb[]) ((Object[]) on9Var2.c);
                if (i >= ivbVarArr.length) {
                    break;
                }
                j(arrayList, ivbVarArr[i], ((kvb[]) ((Object[]) on9Var2.d))[i], false);
                i++;
            }
            on9 on9Var3 = this.h;
            if (on9Var3 == null) {
                on9Var3 = c(false);
                this.h = on9Var3;
            }
            if (!this.i) {
                a(on9Var3, false);
                this.i = true;
            }
            on9 on9Var4 = this.h;
            int i2 = 0;
            while (true) {
                ivb[] ivbVarArr2 = (ivb[]) ((Object[]) on9Var4.c);
                if (i2 >= ivbVarArr2.length) {
                    break;
                }
                j(arrayList2, ivbVarArr2[i2], ((kvb[]) ((Object[]) on9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new ivb(i3, i4), new kvb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new ivb(0, e), this.v, false);
            j(arrayList2, new ivb(e, 0), this.w, false);
            cvb[] q = q(arrayList);
            cvb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(cvb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (cvb[]) objArr;
        }
        if (!this.o) {
            on9 on9Var5 = this.f;
            if (on9Var5 == null) {
                on9Var5 = c(true);
                this.f = on9Var5;
            }
            if (!this.g) {
                a(on9Var5, true);
                this.g = true;
            }
            on9 on9Var6 = this.h;
            if (on9Var6 == null) {
                on9Var6 = c(false);
                this.h = on9Var6;
            }
            if (!this.i) {
                a(on9Var6, false);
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
        ovb.h("Table grid count out of bounds");
        throw null;
    }

    public final on9 f() {
        lvb lvbVar;
        int i;
        Object bvbVar;
        on9 on9Var = this.d;
        boolean z = this.a;
        ovb ovbVar = this.x;
        if (on9Var == null) {
            dvb dvbVar = new dvb(lvb.class, fvb.class);
            int childCount = ovbVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                jvb jvbVar = ovbVar.e(i2).a;
                lvb lvbVar2 = z ? jvbVar.b : jvbVar.a;
                lvb lvbVar3 = lvb.e;
                switch (lvbVar2.a(z).a) {
                    case 3:
                        bvbVar = new bvb();
                        break;
                    default:
                        bvbVar = new fvb();
                        break;
                }
                dvbVar.add(Pair.create(lvbVar2, bvbVar));
            }
            on9Var = dvbVar.c();
            this.d = on9Var;
        }
        if (!this.e) {
            for (fvb fvbVar : (fvb[]) ((Object[]) on9Var.d)) {
                fvbVar.c();
            }
            int childCount2 = ovbVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                hvb e = ovbVar.e(i3);
                jvb jvbVar2 = e.a;
                if (z) {
                    lvbVar = jvbVar2.b;
                    i = e.k;
                } else {
                    lvbVar = jvbVar2.a;
                    i = e.l;
                }
                int f = ovbVar.f(e, z, false) + ovbVar.f(e, z, true) + i;
                float f2 = lvbVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                on9 on9Var2 = this.d;
                fvb fvbVar2 = (fvb) ((Object[]) on9Var2.d)[((int[]) on9Var2.b)[i3]];
                fvbVar2.c &= (lvbVar.c == ovb.U && f2 == 0.0f) ? 0 : 2;
                int a = lvbVar.a(z).a(e, i4);
                fvbVar2.b(a, i4 - a);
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
            ovb ovbVar = this.x;
            if (!z2) {
                int childCount = ovbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    jvb jvbVar = ovbVar.e(i).a;
                    if ((z3 ? jvbVar.b : jvbVar.a).d != 0.0f) {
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
                    iArr2 = new int[ovbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (ovbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = ovbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        jvb jvbVar2 = ovbVar.e(i2).a;
                        f += (z3 ? jvbVar2.b : jvbVar2.a).d;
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
        ovb ovbVar = this.x;
        int childCount = ovbVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            jvb jvbVar = ovbVar.e(i4).a;
            ivb ivbVar = (this.a ? jvbVar.b : jvbVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, ivbVar.a), ivbVar.b), ivbVar.a());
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
        kvb kvbVar = this.w;
        kvb kvbVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            kvbVar2.a = 0;
            kvbVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            kvbVar2.a = 0;
            kvbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        kvbVar2.a = size;
        kvbVar.a = -size;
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
            ovb.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        ovb ovbVar = this.x;
        int childCount = ovbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            jvb jvbVar = ovbVar.e(i2).a;
            float f2 = (this.a ? jvbVar.b : jvbVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(cvb[] cvbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < cvbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (cvb cvbVar : cvbVarArr) {
                    z2 |= m(iArr, cvbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[cvbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = cvbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, cvbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= cvbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    cvb cvbVar2 = cvbVarArr[i5];
                    ivb ivbVar = cvbVar2.a;
                    if (ivbVar.a >= ivbVar.b) {
                        cvbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final cvb[] q(ArrayList arrayList) {
        bs6 bs6Var = new bs6(this, (cvb[]) arrayList.toArray(new cvb[0]));
        int length = ((cvb[][]) bs6Var.d).length;
        for (int i = 0; i < length; i++) {
            bs6Var.z(i);
        }
        return (cvb[]) bs6Var.c;
    }
}
