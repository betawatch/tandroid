// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class plb {
    public final boolean a;
    public gq9 d;
    public gq9 f;
    public gq9 h;
    public int[] j;
    public int[] l;
    public nlb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ zlb x;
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
    public final vlb v = new vlb(0);
    public final vlb w = new vlb(-100000);

    public plb(zlb zlbVar, boolean z) {
        this.x = zlbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, tlb tlbVar, vlb vlbVar, boolean z) {
        if (tlbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((nlb) obj).a.equals(tlbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new nlb(tlbVar, vlbVar));
        }
    }

    public static boolean m(int[] iArr, nlb nlbVar) {
        if (!nlbVar.c) {
            return false;
        }
        tlb tlbVar = nlbVar.a;
        int i = tlbVar.a;
        int i2 = tlbVar.b;
        int i3 = iArr[i] + nlbVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(gq9 gq9Var, boolean z) {
        for (vlb vlbVar : (vlb[]) ((Object[]) gq9Var.d)) {
            vlbVar.a = TLObject.FLAG_31;
        }
        qlb[] qlbVarArr = (qlb[]) ((Object[]) f().d);
        for (int i = 0; i < qlbVarArr.length; i++) {
            int d = qlbVarArr[i].d(z);
            vlb vlbVar2 = (vlb) ((Object[]) gq9Var.d)[((int[]) gq9Var.b)[i]];
            int i2 = vlbVar2.a;
            if (!z) {
                d = -d;
            }
            vlbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        zlb zlbVar = this.x;
        int childCount = zlbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            slb e = zlbVar.e(i);
            ulb ulbVar = e.a;
            boolean z2 = this.a;
            tlb tlbVar = (z2 ? ulbVar.b : ulbVar.a).b;
            int i2 = z ? tlbVar.a : tlbVar.b;
            iArr[i2] = Math.max(iArr[i2], zlbVar.g(e, z2, z));
        }
    }

    public final gq9 c(boolean z) {
        tlb tlbVar;
        olb olbVar = new olb(tlb.class, vlb.class);
        wlb[] wlbVarArr = (wlb[]) ((Object[]) f().c);
        int length = wlbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                tlbVar = wlbVarArr[i].b;
            } else {
                tlb tlbVar2 = wlbVarArr[i].b;
                tlbVar = new tlb(tlbVar2.b, tlbVar2.a);
            }
            vlb vlbVar = new vlb();
            vlbVar.a = TLObject.FLAG_31;
            olbVar.add(Pair.create(tlbVar, vlbVar));
        }
        return olbVar.h();
    }

    public final nlb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gq9 gq9Var = this.f;
            if (gq9Var == null) {
                gq9Var = c(true);
                this.f = gq9Var;
            }
            if (!this.g) {
                a(gq9Var, true);
                this.g = true;
            }
            gq9 gq9Var2 = this.f;
            int i = 0;
            while (true) {
                tlb[] tlbVarArr = (tlb[]) ((Object[]) gq9Var2.c);
                if (i >= tlbVarArr.length) {
                    break;
                }
                j(arrayList, tlbVarArr[i], ((vlb[]) ((Object[]) gq9Var2.d))[i], false);
                i++;
            }
            gq9 gq9Var3 = this.h;
            if (gq9Var3 == null) {
                gq9Var3 = c(false);
                this.h = gq9Var3;
            }
            if (!this.i) {
                a(gq9Var3, false);
                this.i = true;
            }
            gq9 gq9Var4 = this.h;
            int i2 = 0;
            while (true) {
                tlb[] tlbVarArr2 = (tlb[]) ((Object[]) gq9Var4.c);
                if (i2 >= tlbVarArr2.length) {
                    break;
                }
                j(arrayList2, tlbVarArr2[i2], ((vlb[]) ((Object[]) gq9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new tlb(i3, i4), new vlb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new tlb(0, e), this.v, false);
            j(arrayList2, new tlb(e, 0), this.w, false);
            nlb[] q = q(arrayList);
            nlb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(nlb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (nlb[]) objArr;
        }
        if (!this.o) {
            gq9 gq9Var5 = this.f;
            if (gq9Var5 == null) {
                gq9Var5 = c(true);
                this.f = gq9Var5;
            }
            if (!this.g) {
                a(gq9Var5, true);
                this.g = true;
            }
            gq9 gq9Var6 = this.h;
            if (gq9Var6 == null) {
                gq9Var6 = c(false);
                this.h = gq9Var6;
            }
            if (!this.i) {
                a(gq9Var6, false);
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
        zlb.h("Table grid count out of bounds");
        throw null;
    }

    public final gq9 f() {
        wlb wlbVar;
        int i;
        Object mlbVar;
        gq9 gq9Var = this.d;
        boolean z = this.a;
        zlb zlbVar = this.x;
        if (gq9Var == null) {
            olb olbVar = new olb(wlb.class, qlb.class);
            int childCount = zlbVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ulb ulbVar = zlbVar.e(i2).a;
                wlb wlbVar2 = z ? ulbVar.b : ulbVar.a;
                wlb wlbVar3 = wlb.e;
                switch (wlbVar2.a(z).a) {
                    case 3:
                        mlbVar = new mlb();
                        break;
                    default:
                        mlbVar = new qlb();
                        break;
                }
                olbVar.add(Pair.create(wlbVar2, mlbVar));
            }
            gq9Var = olbVar.h();
            this.d = gq9Var;
        }
        if (!this.e) {
            for (qlb qlbVar : (qlb[]) ((Object[]) gq9Var.d)) {
                qlbVar.c();
            }
            int childCount2 = zlbVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                slb e = zlbVar.e(i3);
                ulb ulbVar2 = e.a;
                if (z) {
                    wlbVar = ulbVar2.b;
                    i = e.k;
                } else {
                    wlbVar = ulbVar2.a;
                    i = e.l;
                }
                int f = zlbVar.f(e, z, false) + zlbVar.f(e, z, true) + i;
                float f2 = wlbVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                gq9 gq9Var2 = this.d;
                qlb qlbVar2 = (qlb) ((Object[]) gq9Var2.d)[((int[]) gq9Var2.b)[i3]];
                qlbVar2.c &= (wlbVar.c == zlb.U && f2 == 0.0f) ? 0 : 2;
                int a = wlbVar.a(z).a(e, i4);
                qlbVar2.b(a, i4 - a);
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
            zlb zlbVar = this.x;
            if (!z2) {
                int childCount = zlbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    ulb ulbVar = zlbVar.e(i).a;
                    if ((z3 ? ulbVar.b : ulbVar.a).d != 0.0f) {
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
                    iArr2 = new int[zlbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (zlbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = zlbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        ulb ulbVar2 = zlbVar.e(i2).a;
                        f += (z3 ? ulbVar2.b : ulbVar2.a).d;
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
        zlb zlbVar = this.x;
        int childCount = zlbVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            ulb ulbVar = zlbVar.e(i4).a;
            tlb tlbVar = (this.a ? ulbVar.b : ulbVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, tlbVar.a), tlbVar.b), tlbVar.a());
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
        vlb vlbVar = this.w;
        vlb vlbVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            vlbVar2.a = 0;
            vlbVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            vlbVar2.a = 0;
            vlbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        vlbVar2.a = size;
        vlbVar.a = -size;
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
            zlb.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        zlb zlbVar = this.x;
        int childCount = zlbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ulb ulbVar = zlbVar.e(i2).a;
            float f2 = (this.a ? ulbVar.b : ulbVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(nlb[] nlbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < nlbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (nlb nlbVar : nlbVarArr) {
                    z2 |= m(iArr, nlbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[nlbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = nlbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, nlbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= nlbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    nlb nlbVar2 = nlbVarArr[i5];
                    tlb tlbVar = nlbVar2.a;
                    if (tlbVar.a >= tlbVar.b) {
                        nlbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final nlb[] q(ArrayList arrayList) {
        e5c e5cVar = new e5c(this, (nlb[]) arrayList.toArray(new nlb[0]));
        int length = ((nlb[][]) e5cVar.d).length;
        for (int i = 0; i < length; i++) {
            e5cVar.w(i);
        }
        return (nlb[]) e5cVar.c;
    }
}
