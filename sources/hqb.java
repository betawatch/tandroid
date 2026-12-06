// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hqb {
    public final boolean a;
    public ou9 d;
    public ou9 f;
    public ou9 h;
    public int[] j;
    public int[] l;
    public fqb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ rqb x;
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
    public final nqb v = new nqb(0);
    public final nqb w = new nqb(-100000);

    public hqb(rqb rqbVar, boolean z) {
        this.x = rqbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, lqb lqbVar, nqb nqbVar, boolean z) {
        if (lqbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((fqb) obj).a.equals(lqbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new fqb(lqbVar, nqbVar));
        }
    }

    public static boolean m(int[] iArr, fqb fqbVar) {
        if (!fqbVar.c) {
            return false;
        }
        lqb lqbVar = fqbVar.a;
        int i = lqbVar.a;
        int i2 = lqbVar.b;
        int i3 = iArr[i] + fqbVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(ou9 ou9Var, boolean z) {
        for (nqb nqbVar : (nqb[]) ((Object[]) ou9Var.d)) {
            nqbVar.a = TLObject.FLAG_31;
        }
        iqb[] iqbVarArr = (iqb[]) ((Object[]) f().d);
        for (int i = 0; i < iqbVarArr.length; i++) {
            int d = iqbVarArr[i].d(z);
            nqb nqbVar2 = (nqb) ((Object[]) ou9Var.d)[((int[]) ou9Var.b)[i]];
            int i2 = nqbVar2.a;
            if (!z) {
                d = -d;
            }
            nqbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        rqb rqbVar = this.x;
        int childCount = rqbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            kqb e = rqbVar.e(i);
            mqb mqbVar = e.a;
            boolean z2 = this.a;
            lqb lqbVar = (z2 ? mqbVar.b : mqbVar.a).b;
            int i2 = z ? lqbVar.a : lqbVar.b;
            iArr[i2] = Math.max(iArr[i2], rqbVar.g(e, z2, z));
        }
    }

    public final ou9 c(boolean z) {
        lqb lqbVar;
        gqb gqbVar = new gqb(lqb.class, nqb.class);
        oqb[] oqbVarArr = (oqb[]) ((Object[]) f().c);
        int length = oqbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                lqbVar = oqbVarArr[i].b;
            } else {
                lqb lqbVar2 = oqbVarArr[i].b;
                lqbVar = new lqb(lqbVar2.b, lqbVar2.a);
            }
            nqb nqbVar = new nqb();
            nqbVar.a = TLObject.FLAG_31;
            gqbVar.add(Pair.create(lqbVar, nqbVar));
        }
        return gqbVar.h();
    }

    public final fqb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ou9 ou9Var = this.f;
            if (ou9Var == null) {
                ou9Var = c(true);
                this.f = ou9Var;
            }
            if (!this.g) {
                a(ou9Var, true);
                this.g = true;
            }
            ou9 ou9Var2 = this.f;
            int i = 0;
            while (true) {
                lqb[] lqbVarArr = (lqb[]) ((Object[]) ou9Var2.c);
                if (i >= lqbVarArr.length) {
                    break;
                }
                j(arrayList, lqbVarArr[i], ((nqb[]) ((Object[]) ou9Var2.d))[i], false);
                i++;
            }
            ou9 ou9Var3 = this.h;
            if (ou9Var3 == null) {
                ou9Var3 = c(false);
                this.h = ou9Var3;
            }
            if (!this.i) {
                a(ou9Var3, false);
                this.i = true;
            }
            ou9 ou9Var4 = this.h;
            int i2 = 0;
            while (true) {
                lqb[] lqbVarArr2 = (lqb[]) ((Object[]) ou9Var4.c);
                if (i2 >= lqbVarArr2.length) {
                    break;
                }
                j(arrayList2, lqbVarArr2[i2], ((nqb[]) ((Object[]) ou9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new lqb(i3, i4), new nqb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new lqb(0, e), this.v, false);
            j(arrayList2, new lqb(e, 0), this.w, false);
            fqb[] q = q(arrayList);
            fqb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(fqb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (fqb[]) objArr;
        }
        if (!this.o) {
            ou9 ou9Var5 = this.f;
            if (ou9Var5 == null) {
                ou9Var5 = c(true);
                this.f = ou9Var5;
            }
            if (!this.g) {
                a(ou9Var5, true);
                this.g = true;
            }
            ou9 ou9Var6 = this.h;
            if (ou9Var6 == null) {
                ou9Var6 = c(false);
                this.h = ou9Var6;
            }
            if (!this.i) {
                a(ou9Var6, false);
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
        rqb.h("Table grid count out of bounds");
        throw null;
    }

    public final ou9 f() {
        oqb oqbVar;
        int i;
        Object eqbVar;
        ou9 ou9Var = this.d;
        boolean z = this.a;
        rqb rqbVar = this.x;
        if (ou9Var == null) {
            gqb gqbVar = new gqb(oqb.class, iqb.class);
            int childCount = rqbVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                mqb mqbVar = rqbVar.e(i2).a;
                oqb oqbVar2 = z ? mqbVar.b : mqbVar.a;
                oqb oqbVar3 = oqb.e;
                switch (oqbVar2.a(z).a) {
                    case 3:
                        eqbVar = new eqb();
                        break;
                    default:
                        eqbVar = new iqb();
                        break;
                }
                gqbVar.add(Pair.create(oqbVar2, eqbVar));
            }
            ou9Var = gqbVar.h();
            this.d = ou9Var;
        }
        if (!this.e) {
            for (iqb iqbVar : (iqb[]) ((Object[]) ou9Var.d)) {
                iqbVar.c();
            }
            int childCount2 = rqbVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                kqb e = rqbVar.e(i3);
                mqb mqbVar2 = e.a;
                if (z) {
                    oqbVar = mqbVar2.b;
                    i = e.k;
                } else {
                    oqbVar = mqbVar2.a;
                    i = e.l;
                }
                int f = rqbVar.f(e, z, false) + rqbVar.f(e, z, true) + i;
                float f2 = oqbVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                ou9 ou9Var2 = this.d;
                iqb iqbVar2 = (iqb) ((Object[]) ou9Var2.d)[((int[]) ou9Var2.b)[i3]];
                iqbVar2.c &= (oqbVar.c == rqb.U && f2 == 0.0f) ? 0 : 2;
                int a = oqbVar.a(z).a(e, i4);
                iqbVar2.b(a, i4 - a);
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
            rqb rqbVar = this.x;
            if (!z2) {
                int childCount = rqbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    mqb mqbVar = rqbVar.e(i).a;
                    if ((z3 ? mqbVar.b : mqbVar.a).d != 0.0f) {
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
                    iArr2 = new int[rqbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (rqbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = rqbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        mqb mqbVar2 = rqbVar.e(i2).a;
                        f += (z3 ? mqbVar2.b : mqbVar2.a).d;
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
        rqb rqbVar = this.x;
        int childCount = rqbVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            mqb mqbVar = rqbVar.e(i4).a;
            lqb lqbVar = (this.a ? mqbVar.b : mqbVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, lqbVar.a), lqbVar.b), lqbVar.a());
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
        nqb nqbVar = this.w;
        nqb nqbVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            nqbVar2.a = 0;
            nqbVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            nqbVar2.a = 0;
            nqbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        nqbVar2.a = size;
        nqbVar.a = -size;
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
            rqb.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        rqb rqbVar = this.x;
        int childCount = rqbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            mqb mqbVar = rqbVar.e(i2).a;
            float f2 = (this.a ? mqbVar.b : mqbVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(fqb[] fqbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < fqbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (fqb fqbVar : fqbVarArr) {
                    z2 |= m(iArr, fqbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[fqbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = fqbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, fqbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= fqbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    fqb fqbVar2 = fqbVarArr[i5];
                    lqb lqbVar = fqbVar2.a;
                    if (lqbVar.a >= lqbVar.b) {
                        fqbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final fqb[] q(ArrayList arrayList) {
        v9c v9cVar = new v9c(this, (fqb[]) arrayList.toArray(new fqb[0]));
        int length = ((fqb[][]) v9cVar.d).length;
        for (int i = 0; i < length; i++) {
            v9cVar.w(i);
        }
        return (fqb[]) v9cVar.c;
    }
}
