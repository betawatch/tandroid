// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class l97 implements c07, b07 {
    public final c07[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public b07 f;
    public acc h;
    public c07[] n;
    public ut2 r;

    public l97(hn7 hn7Var, long[] jArr, c07... c07VarArr) {
        this.a = c07VarArr;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.r = new ut2(ii9Var, ii9Var);
        this.c = new IdentityHashMap();
        this.n = new c07[0];
        this.b = new boolean[c07VarArr.length];
        for (int i = 0; i < c07VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new y1c(c07VarArr[i], j);
            }
        }
    }

    @Override // b07
    public final void a(c07 c07Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(c07Var);
        if (arrayList.isEmpty()) {
            c07[] c07VarArr = this.a;
            int i = 0;
            for (c07 c07Var2 : c07VarArr) {
                i += c07Var2.s().a;
            }
            zbc[] zbcVarArr = new zbc[i];
            int i2 = 0;
            for (int i3 = 0; i3 < c07VarArr.length; i3++) {
                acc s = c07VarArr[i3].s();
                int i4 = s.a;
                int i5 = 0;
                while (i5 < i4) {
                    zbc a = s.a(i5);
                    int i6 = a.a;
                    hs4[] hs4VarArr = new hs4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        hs4 hs4Var = a.d[i7];
                        gs4 a2 = hs4Var.a();
                        String str = hs4Var.n;
                        c07[] c07VarArr2 = c07VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = hs4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        hs4VarArr[i7] = new hs4(a2);
                        i7++;
                        c07VarArr = c07VarArr2;
                    }
                    c07[] c07VarArr3 = c07VarArr;
                    zbc zbcVar = new zbc(i3 + ":" + a.b, hs4VarArr);
                    this.e.put(zbcVar, a);
                    zbcVarArr[i2] = zbcVar;
                    i5++;
                    i2++;
                    c07VarArr = c07VarArr3;
                }
            }
            this.h = new acc(zbcVarArr);
            b07 b07Var = this.f;
            b07Var.getClass();
            b07Var.a(this);
        }
    }

    @Override // hha
    public final void c(iha ihaVar) {
        b07 b07Var = this.f;
        b07Var.getClass();
        b07Var.c(this);
    }

    @Override // iha
    public final boolean d() {
        return this.r.d();
    }

    @Override // c07
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[ca4VarArr.length];
        int[] iArr3 = new int[ca4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = ca4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            x1a x1aVar = x1aVarArr[i2];
            Integer num = x1aVar == null ? null : (Integer) identityHashMap.get(x1aVar);
            iArr2[i2] = num == null ? -1 : num.intValue();
            ca4 ca4Var = ca4VarArr[i2];
            if (ca4Var != null) {
                String str = ca4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = ca4VarArr.length;
        x1a[] x1aVarArr2 = new x1a[length2];
        x1a[] x1aVarArr3 = new x1a[ca4VarArr.length];
        ca4[] ca4VarArr2 = new ca4[ca4VarArr.length];
        c07[] c07VarArr = this.a;
        ArrayList arrayList = new ArrayList(c07VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < c07VarArr.length) {
            int i4 = i;
            while (i4 < ca4VarArr.length) {
                x1aVarArr3[i4] = iArr2[i4] == i3 ? x1aVarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    ca4 ca4Var2 = ca4VarArr[i4];
                    ca4Var2.getClass();
                    iArr = iArr2;
                    zbc zbcVar = (zbc) this.e.get(ca4Var2.c());
                    zbcVar.getClass();
                    ca4VarArr2[i4] = new k97(ca4Var2, zbcVar);
                } else {
                    iArr = iArr2;
                    ca4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            c07[] c07VarArr2 = c07VarArr;
            int i5 = i3;
            long e = c07VarArr2[i3].e(ca4VarArr2, zArr, x1aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                prb.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < ca4VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    x1a x1aVar2 = x1aVarArr3[i6];
                    x1aVar2.getClass();
                    x1aVarArr2[i6] = x1aVarArr3[i6];
                    identityHashMap.put(x1aVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    k7f.p(x1aVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(c07VarArr2[i5]);
            }
            i3 = i5 + 1;
            c07VarArr = c07VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(x1aVarArr2, i7, x1aVarArr, i7, length2);
        this.n = (c07[]) arrayList.toArray(new c07[i7]);
        this.r = new ut2(arrayList, y3f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override // c07
    public final void f() {
        for (c07 c07Var : this.a) {
            c07Var.f();
        }
    }

    @Override // iha
    public final long g() {
        return this.r.g();
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        c07[] c07VarArr = this.n;
        return (c07VarArr.length > 0 ? c07VarArr[0] : this.a[0]).h(j, y7aVar);
    }

    @Override // c07
    public final void k() {
        for (c07 c07Var : this.a) {
            c07Var.k();
        }
    }

    @Override // c07
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            c07[] c07VarArr = this.n;
            if (i >= c07VarArr.length) {
                return m;
            }
            if (c07VarArr[i].m(m) != m) {
                prb.b("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // c07
    public final void n(long j) {
        for (c07 c07Var : this.n) {
            c07Var.n(j);
        }
    }

    @Override // c07
    public final long p() {
        long j;
        c07 c07Var;
        c07[] c07VarArr = this.n;
        int length = c07VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            c07 c07Var2 = c07VarArr[i];
            long p = c07Var2.p();
            if (p == j2) {
                j = j2;
                if (j3 != j && c07Var2.m(j3) != j3) {
                    prb.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                c07[] c07VarArr2 = this.n;
                int length2 = c07VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (c07Var = c07VarArr2[i2]) == c07Var2) {
                        break;
                    }
                    if (c07Var.m(p) != p) {
                        prb.b("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = p;
            } else {
                j = j2;
                if (p != j3) {
                    prb.b("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        this.f = b07Var;
        ArrayList arrayList = this.d;
        c07[] c07VarArr = this.a;
        Collections.addAll(arrayList, c07VarArr);
        for (c07 c07Var : c07VarArr) {
            c07Var.q(this, j);
        }
    }

    @Override // c07
    public final acc s() {
        acc accVar = this.h;
        accVar.getClass();
        return accVar;
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.u(ph6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((c07) arrayList.get(i)).u(ph6Var);
        }
        return false;
    }

    @Override // iha
    public final long v() {
        return this.r.v();
    }

    @Override // iha
    public final void w(long j) {
        this.r.w(j);
    }
}
