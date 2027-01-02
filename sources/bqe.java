// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bqe {
    public final boolean a;
    public lu6 d;
    public lu6 f;
    public lu6 h;
    public int[] j;
    public int[] l;
    public zpe[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ kqe x;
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
    public final hqe v = new hqe(0);
    public final hqe w = new hqe(-100000);

    public bqe(kqe kqeVar, boolean z) {
        this.x = kqeVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, fqe fqeVar, hqe hqeVar, boolean z) {
        if (fqeVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((zpe) obj).a.equals(fqeVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new zpe(fqeVar, hqeVar));
        }
    }

    public static boolean m(int[] iArr, zpe zpeVar) {
        if (!zpeVar.c) {
            return false;
        }
        fqe fqeVar = zpeVar.a;
        int i = fqeVar.a;
        int i2 = fqeVar.b;
        int i3 = iArr[i] + zpeVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(lu6 lu6Var, boolean z) {
        for (hqe hqeVar : (hqe[]) ((Object[]) lu6Var.d)) {
            hqeVar.a = TLObject.FLAG_31;
        }
        cqe[] cqeVarArr = (cqe[]) ((Object[]) f().d);
        for (int i = 0; i < cqeVarArr.length; i++) {
            int d = cqeVarArr[i].d(z);
            hqe hqeVar2 = (hqe) ((Object[]) lu6Var.d)[((int[]) lu6Var.b)[i]];
            int i2 = hqeVar2.a;
            if (!z) {
                d = -d;
            }
            hqeVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        kqe kqeVar = this.x;
        int childCount = kqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            eqe e = kqeVar.e(i);
            gqe gqeVar = e.a;
            boolean z2 = this.a;
            fqe fqeVar = (z2 ? gqeVar.b : gqeVar.a).b;
            int i2 = z ? fqeVar.a : fqeVar.b;
            iArr[i2] = Math.max(iArr[i2], kqeVar.g(e, z2, z));
        }
    }

    public final lu6 c(boolean z) {
        fqe fqeVar;
        aqe aqeVar = new aqe(fqe.class, hqe.class);
        iqe[] iqeVarArr = (iqe[]) ((Object[]) f().c);
        int length = iqeVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                fqeVar = iqeVarArr[i].b;
            } else {
                fqe fqeVar2 = iqeVarArr[i].b;
                fqeVar = new fqe(fqeVar2.b, fqeVar2.a);
            }
            hqe hqeVar = new hqe();
            hqeVar.a = TLObject.FLAG_31;
            aqeVar.add(Pair.create(fqeVar, hqeVar));
        }
        return aqeVar.c();
    }

    public final zpe[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            lu6 lu6Var = this.f;
            if (lu6Var == null) {
                lu6Var = c(true);
                this.f = lu6Var;
            }
            if (!this.g) {
                a(lu6Var, true);
                this.g = true;
            }
            lu6 lu6Var2 = this.f;
            int i = 0;
            while (true) {
                fqe[] fqeVarArr = (fqe[]) ((Object[]) lu6Var2.c);
                if (i >= fqeVarArr.length) {
                    break;
                }
                j(arrayList, fqeVarArr[i], ((hqe[]) ((Object[]) lu6Var2.d))[i], false);
                i++;
            }
            lu6 lu6Var3 = this.h;
            if (lu6Var3 == null) {
                lu6Var3 = c(false);
                this.h = lu6Var3;
            }
            if (!this.i) {
                a(lu6Var3, false);
                this.i = true;
            }
            lu6 lu6Var4 = this.h;
            int i2 = 0;
            while (true) {
                fqe[] fqeVarArr2 = (fqe[]) ((Object[]) lu6Var4.c);
                if (i2 >= fqeVarArr2.length) {
                    break;
                }
                j(arrayList2, fqeVarArr2[i2], ((hqe[]) ((Object[]) lu6Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new fqe(i3, i4), new hqe(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new fqe(0, e), this.v, false);
            j(arrayList2, new fqe(e, 0), this.w, false);
            zpe[] q = q(arrayList);
            zpe[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(zpe[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (zpe[]) objArr;
        }
        if (!this.o) {
            lu6 lu6Var5 = this.f;
            if (lu6Var5 == null) {
                lu6Var5 = c(true);
                this.f = lu6Var5;
            }
            if (!this.g) {
                a(lu6Var5, true);
                this.g = true;
            }
            lu6 lu6Var6 = this.h;
            if (lu6Var6 == null) {
                lu6Var6 = c(false);
                this.h = lu6Var6;
            }
            if (!this.i) {
                a(lu6Var6, false);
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
        kqe.h("Table grid count out of bounds");
        throw null;
    }

    public final lu6 f() {
        iqe iqeVar;
        int i;
        Object ypeVar;
        lu6 lu6Var = this.d;
        boolean z = this.a;
        kqe kqeVar = this.x;
        if (lu6Var == null) {
            aqe aqeVar = new aqe(iqe.class, cqe.class);
            int childCount = kqeVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                gqe gqeVar = kqeVar.e(i2).a;
                iqe iqeVar2 = z ? gqeVar.b : gqeVar.a;
                iqe iqeVar3 = iqe.e;
                switch (iqeVar2.a(z).a) {
                    case 3:
                        ypeVar = new ype();
                        break;
                    default:
                        ypeVar = new cqe();
                        break;
                }
                aqeVar.add(Pair.create(iqeVar2, ypeVar));
            }
            lu6Var = aqeVar.c();
            this.d = lu6Var;
        }
        if (!this.e) {
            for (cqe cqeVar : (cqe[]) ((Object[]) lu6Var.d)) {
                cqeVar.c();
            }
            int childCount2 = kqeVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                eqe e = kqeVar.e(i3);
                gqe gqeVar2 = e.a;
                if (z) {
                    iqeVar = gqeVar2.b;
                    i = e.k;
                } else {
                    iqeVar = gqeVar2.a;
                    i = e.l;
                }
                int f = kqeVar.f(e, z, false) + kqeVar.f(e, z, true) + i;
                float f2 = iqeVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                lu6 lu6Var2 = this.d;
                cqe cqeVar2 = (cqe) ((Object[]) lu6Var2.d)[((int[]) lu6Var2.b)[i3]];
                cqeVar2.c &= (iqeVar.c == kqe.a0 && f2 == 0.0f) ? 0 : 2;
                int a = iqeVar.a(z).a(e, i4);
                cqeVar2.b(a, i4 - a);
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
            kqe kqeVar = this.x;
            if (!z2) {
                int childCount = kqeVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    gqe gqeVar = kqeVar.e(i).a;
                    if ((z3 ? gqeVar.b : gqeVar.a).d != 0.0f) {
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
                    iArr2 = new int[kqeVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (kqeVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = kqeVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        gqe gqeVar2 = kqeVar.e(i2).a;
                        f += (z3 ? gqeVar2.b : gqeVar2.a).d;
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
        kqe kqeVar = this.x;
        int childCount = kqeVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            gqe gqeVar = kqeVar.e(i4).a;
            fqe fqeVar = (this.a ? gqeVar.b : gqeVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, fqeVar.a), fqeVar.b), fqeVar.a());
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
        hqe hqeVar = this.w;
        hqe hqeVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            hqeVar2.a = 0;
            hqeVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            hqeVar2.a = 0;
            hqeVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        hqeVar2.a = size;
        hqeVar.a = -size;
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
            kqe.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        kqe kqeVar = this.x;
        int childCount = kqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            gqe gqeVar = kqeVar.e(i2).a;
            float f2 = (this.a ? gqeVar.b : gqeVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(zpe[] zpeVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < zpeVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (zpe zpeVar : zpeVarArr) {
                    z2 |= m(iArr, zpeVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[zpeVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = zpeVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, zpeVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= zpeVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    zpe zpeVar2 = zpeVarArr[i5];
                    fqe fqeVar = zpeVar2.a;
                    if (fqeVar.a >= fqeVar.b) {
                        zpeVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final zpe[] q(ArrayList arrayList) {
        hm6 hm6Var = new hm6(this, (zpe[]) arrayList.toArray(new zpe[0]));
        int length = ((zpe[][]) hm6Var.d).length;
        for (int i = 0; i < length; i++) {
            hm6Var.K(i);
        }
        return (zpe[]) hm6Var.c;
    }
}
