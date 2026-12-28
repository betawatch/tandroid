// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k97 implements f07, e07 {
    public final f07[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public e07 f;
    public xwe h;
    public f07[] n;
    public ft2 r;

    public k97(gn7 gn7Var, long[] jArr, f07... f07VarArr) {
        this.a = f07VarArr;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.r = new ft2(oh9Var, oh9Var);
        this.c = new IdentityHashMap();
        this.n = new f07[0];
        this.b = new boolean[f07VarArr.length];
        for (int i = 0; i < f07VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new sme(f07VarArr[i], j);
            }
        }
    }

    @Override // f07
    public final long b(long j) {
        boolean z = true;
        for (f07 f07Var : this.a) {
            z &= f07Var.b(j) == j;
        }
        if (z) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override // e07
    public final void d(f07 f07Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(f07Var);
        if (arrayList.isEmpty()) {
            f07[] f07VarArr = this.a;
            int i = 0;
            for (f07 f07Var2 : f07VarArr) {
                i += f07Var2.s().a;
            }
            wwe[] wweVarArr = new wwe[i];
            int i2 = 0;
            for (int i3 = 0; i3 < f07VarArr.length; i3++) {
                xwe s = f07VarArr[i3].s();
                int i4 = s.a;
                int i5 = 0;
                while (i5 < i4) {
                    wwe a = s.a(i5);
                    int i6 = a.a;
                    dt4[] dt4VarArr = new dt4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        dt4 dt4Var = a.d[i7];
                        ct4 a2 = dt4Var.a();
                        String str = dt4Var.n;
                        f07[] f07VarArr2 = f07VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = dt4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        dt4VarArr[i7] = new dt4(a2);
                        i7++;
                        f07VarArr = f07VarArr2;
                    }
                    f07[] f07VarArr3 = f07VarArr;
                    wwe wweVar = new wwe(i3 + ":" + a.b, dt4VarArr);
                    this.e.put(wweVar, a);
                    wweVarArr[i2] = wweVar;
                    i5++;
                    i2++;
                    f07VarArr = f07VarArr3;
                }
            }
            this.h = new xwe(wweVarArr);
            e07 e07Var = this.f;
            e07Var.getClass();
            e07Var.d(this);
        }
    }

    @Override // oga
    public final boolean f() {
        return this.r.f();
    }

    @Override // f07
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[ra4VarArr.length];
        int[] iArr3 = new int[ra4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = ra4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            f1a f1aVar = f1aVarArr[i2];
            Integer num = f1aVar == null ? null : (Integer) identityHashMap.get(f1aVar);
            iArr2[i2] = num == null ? -1 : num.intValue();
            ra4 ra4Var = ra4VarArr[i2];
            if (ra4Var != null) {
                String str = ra4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = ra4VarArr.length;
        f1a[] f1aVarArr2 = new f1a[length2];
        f1a[] f1aVarArr3 = new f1a[ra4VarArr.length];
        ra4[] ra4VarArr2 = new ra4[ra4VarArr.length];
        f07[] f07VarArr = this.a;
        ArrayList arrayList = new ArrayList(f07VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < f07VarArr.length) {
            int i4 = i;
            while (i4 < ra4VarArr.length) {
                f1aVarArr3[i4] = iArr2[i4] == i3 ? f1aVarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    ra4 ra4Var2 = ra4VarArr[i4];
                    ra4Var2.getClass();
                    iArr = iArr2;
                    wwe wweVar = (wwe) this.e.get(ra4Var2.c());
                    wweVar.getClass();
                    ra4VarArr2[i4] = new j97(ra4Var2, wweVar);
                } else {
                    iArr = iArr2;
                    ra4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            f07[] f07VarArr2 = f07VarArr;
            int i5 = i3;
            long g = f07VarArr2[i3].g(ra4VarArr2, zArr, f1aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = g;
            } else if (g != j2) {
                vce.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < ra4VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    f1a f1aVar2 = f1aVarArr3[i6];
                    f1aVar2.getClass();
                    f1aVarArr2[i6] = f1aVarArr3[i6];
                    identityHashMap.put(f1aVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    evh.q(f1aVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(f07VarArr2[i5]);
            }
            i3 = i5 + 1;
            f07VarArr = f07VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(f1aVarArr2, i7, f1aVarArr, i7, length2);
        this.n = (f07[]) arrayList.toArray(new f07[i7]);
        this.r = new ft2(arrayList, zqh.b(arrayList, new g51((byte) 16)));
        return j2;
    }

    @Override // f07
    public final void h() {
        for (f07 f07Var : this.a) {
            f07Var.h();
        }
    }

    @Override // oga
    public final long j() {
        return this.r.j();
    }

    @Override // f07
    public final long k(long j, g7a g7aVar) {
        f07[] f07VarArr = this.n;
        return (f07VarArr.length > 0 ? f07VarArr[0] : this.a[0]).k(j, g7aVar);
    }

    @Override // f07
    public final void l() {
        for (f07 f07Var : this.a) {
            f07Var.l();
        }
    }

    @Override // f07
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            f07[] f07VarArr = this.n;
            if (i >= f07VarArr.length) {
                return m;
            }
            if (f07VarArr[i].m(m) != m) {
                vce.b("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // f07
    public final void n(long j) {
        for (f07 f07Var : this.n) {
            f07Var.n(j);
        }
    }

    @Override // nga
    public final void p(oga ogaVar) {
        e07 e07Var = this.f;
        e07Var.getClass();
        e07Var.p(this);
    }

    @Override // f07
    public final long q() {
        long j;
        f07 f07Var;
        f07[] f07VarArr = this.n;
        int length = f07VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            f07 f07Var2 = f07VarArr[i];
            long q = f07Var2.q();
            if (q == j2) {
                j = j2;
                if (j3 != j && f07Var2.m(j3) != j3) {
                    vce.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                f07[] f07VarArr2 = this.n;
                int length2 = f07VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (f07Var = f07VarArr2[i2]) == f07Var2) {
                        break;
                    }
                    if (f07Var.m(q) != q) {
                        vce.b("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = q;
            } else {
                j = j2;
                if (q != j3) {
                    vce.b("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // f07
    public final void r(e07 e07Var, long j) {
        this.f = e07Var;
        ArrayList arrayList = this.d;
        f07[] f07VarArr = this.a;
        Collections.addAll(arrayList, f07VarArr);
        for (f07 f07Var : f07VarArr) {
            f07Var.r(this, j);
        }
    }

    @Override // f07
    public final xwe s() {
        xwe xweVar = this.h;
        xweVar.getClass();
        return xweVar;
    }

    @Override // oga
    public final boolean t(sh6 sh6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.t(sh6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((f07) arrayList.get(i)).t(sh6Var);
        }
        return false;
    }

    @Override // oga
    public final long u() {
        return this.r.u();
    }

    @Override // oga
    public final void v(long j) {
        this.r.v(j);
    }
}
