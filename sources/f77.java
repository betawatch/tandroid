// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class f77 implements vx6, ux6 {
    public final vx6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public ux6 f;
    public s7c h;
    public vx6[] n;
    public at2 r;

    public f77(xk7 xk7Var, long[] jArr, vx6... vx6VarArr) {
        this.a = vx6VarArr;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        this.r = new at2(te9Var, te9Var);
        this.c = new IdentityHashMap();
        this.n = new vx6[0];
        this.b = new boolean[vx6VarArr.length];
        for (int i = 0; i < vx6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new nxb(vx6VarArr[i], j);
            }
        }
    }

    @Override // ux6
    public final void a(vx6 vx6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(vx6Var);
        if (arrayList.isEmpty()) {
            vx6[] vx6VarArr = this.a;
            int i = 0;
            for (vx6 vx6Var2 : vx6VarArr) {
                i += vx6Var2.q().a;
            }
            r7c[] r7cVarArr = new r7c[i];
            int i2 = 0;
            for (int i3 = 0; i3 < vx6VarArr.length; i3++) {
                s7c q = vx6VarArr[i3].q();
                int i4 = q.a;
                int i5 = 0;
                while (i5 < i4) {
                    r7c a = q.a(i5);
                    int i6 = a.a;
                    er4[] er4VarArr = new er4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        er4 er4Var = a.d[i7];
                        dr4 a2 = er4Var.a();
                        String str = er4Var.n;
                        vx6[] vx6VarArr2 = vx6VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = er4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        er4VarArr[i7] = new er4(a2);
                        i7++;
                        vx6VarArr = vx6VarArr2;
                    }
                    vx6[] vx6VarArr3 = vx6VarArr;
                    r7c r7cVar = new r7c(i3 + ":" + a.b, er4VarArr);
                    this.e.put(r7cVar, a);
                    r7cVarArr[i2] = r7cVar;
                    i5++;
                    i2++;
                    vx6VarArr = vx6VarArr3;
                }
            }
            this.h = new s7c(r7cVarArr);
            ux6 ux6Var = this.f;
            ux6Var.getClass();
            ux6Var.a(this);
        }
    }

    @Override // vx6
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[g94VarArr.length];
        int[] iArr3 = new int[g94VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = g94VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            ky9 ky9Var = ky9VarArr[i2];
            Integer num = ky9Var == null ? null : (Integer) identityHashMap.get(ky9Var);
            iArr2[i2] = num == null ? -1 : num.intValue();
            g94 g94Var = g94VarArr[i2];
            if (g94Var != null) {
                String str = g94Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = g94VarArr.length;
        ky9[] ky9VarArr2 = new ky9[length2];
        ky9[] ky9VarArr3 = new ky9[g94VarArr.length];
        g94[] g94VarArr2 = new g94[g94VarArr.length];
        vx6[] vx6VarArr = this.a;
        ArrayList arrayList = new ArrayList(vx6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < vx6VarArr.length) {
            int i4 = i;
            while (i4 < g94VarArr.length) {
                ky9VarArr3[i4] = iArr2[i4] == i3 ? ky9VarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    g94 g94Var2 = g94VarArr[i4];
                    g94Var2.getClass();
                    iArr = iArr2;
                    r7c r7cVar = (r7c) this.e.get(g94Var2.c());
                    r7cVar.getClass();
                    g94VarArr2[i4] = new e77(g94Var2, r7cVar);
                } else {
                    iArr = iArr2;
                    g94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            vx6[] vx6VarArr2 = vx6VarArr;
            int i5 = i3;
            long c = vx6VarArr2[i3].c(g94VarArr2, zArr, ky9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                knb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < g94VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    ky9 ky9Var2 = ky9VarArr3[i6];
                    ky9Var2.getClass();
                    ky9VarArr2[i6] = ky9VarArr3[i6];
                    identityHashMap.put(ky9Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    v2f.p(ky9VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(vx6VarArr2[i5]);
            }
            i3 = i5 + 1;
            vx6VarArr = vx6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ky9VarArr2, i7, ky9VarArr, i7, length2);
        this.n = (vx6[]) arrayList.toArray(new vx6[i7]);
        this.r = new at2(arrayList, jze.b(arrayList, new o41((byte) 16)));
        return j2;
    }

    @Override // vx6
    public final void d() {
        for (vx6 vx6Var : this.a) {
            vx6Var.d();
        }
    }

    @Override // vda
    public final long e() {
        return this.r.e();
    }

    @Override // vda
    public final boolean f() {
        return this.r.f();
    }

    @Override // vx6
    public final long h(long j, l4a l4aVar) {
        vx6[] vx6VarArr = this.n;
        return (vx6VarArr.length > 0 ? vx6VarArr[0] : this.a[0]).h(j, l4aVar);
    }

    @Override // vx6
    public final void j() {
        for (vx6 vx6Var : this.a) {
            vx6Var.j();
        }
    }

    @Override // vx6
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            vx6[] vx6VarArr = this.n;
            if (i >= vx6VarArr.length) {
                return k;
            }
            if (vx6VarArr[i].k(k) != k) {
                knb.g("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // vx6
    public final void l(long j) {
        for (vx6 vx6Var : this.n) {
            vx6Var.l(j);
        }
    }

    @Override // vx6
    public final long n() {
        long j;
        vx6 vx6Var;
        vx6[] vx6VarArr = this.n;
        int length = vx6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            vx6 vx6Var2 = vx6VarArr[i];
            long n = vx6Var2.n();
            if (n == j2) {
                j = j2;
                if (j3 != j && vx6Var2.k(j3) != j3) {
                    knb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                vx6[] vx6VarArr2 = this.n;
                int length2 = vx6VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (vx6Var = vx6VarArr2[i2]) == vx6Var2) {
                        break;
                    }
                    if (vx6Var.k(n) != n) {
                        knb.g("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = n;
            } else {
                j = j2;
                if (n != j3) {
                    knb.g("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // vx6
    public final void o(ux6 ux6Var, long j) {
        this.f = ux6Var;
        ArrayList arrayList = this.d;
        vx6[] vx6VarArr = this.a;
        Collections.addAll(arrayList, vx6VarArr);
        for (vx6 vx6Var : vx6VarArr) {
            vx6Var.o(this, j);
        }
    }

    @Override // vx6
    public final s7c q() {
        s7c s7cVar = this.h;
        s7cVar.getClass();
        return s7cVar;
    }

    @Override // vda
    public final boolean r(ye6 ye6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.r(ye6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((vx6) arrayList.get(i)).r(ye6Var);
        }
        return false;
    }

    @Override // vda
    public final long s() {
        return this.r.s();
    }

    @Override // uda
    public final void t(vda vdaVar) {
        ux6 ux6Var = this.f;
        ux6Var.getClass();
        ux6Var.t(this);
    }

    @Override // vda
    public final void u(long j) {
        this.r.u(j);
    }
}
