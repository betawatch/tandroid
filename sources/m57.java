// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m57 implements ew6, dw6 {
    public final ew6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public dw6 f;
    public s5c h;
    public ew6[] n;
    public or2 r;

    public m57(cj7 cj7Var, long[] jArr, ew6... ew6VarArr) {
        this.a = ew6VarArr;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.r = new or2(yc9Var, yc9Var);
        this.c = new IdentityHashMap();
        this.n = new ew6[0];
        this.b = new boolean[ew6VarArr.length];
        for (int i = 0; i < ew6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new ovb(ew6VarArr[i], j);
            }
        }
    }

    @Override // dw6
    public final void a(ew6 ew6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(ew6Var);
        if (arrayList.isEmpty()) {
            ew6[] ew6VarArr = this.a;
            int i = 0;
            for (ew6 ew6Var2 : ew6VarArr) {
                i += ew6Var2.q().a;
            }
            r5c[] r5cVarArr = new r5c[i];
            int i2 = 0;
            for (int i3 = 0; i3 < ew6VarArr.length; i3++) {
                s5c q = ew6VarArr[i3].q();
                int i4 = q.a;
                int i5 = 0;
                while (i5 < i4) {
                    r5c a = q.a(i5);
                    int i6 = a.a;
                    np4[] np4VarArr = new np4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        np4 np4Var = a.d[i7];
                        mp4 a2 = np4Var.a();
                        String str = np4Var.n;
                        ew6[] ew6VarArr2 = ew6VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = np4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        np4VarArr[i7] = new np4(a2);
                        i7++;
                        ew6VarArr = ew6VarArr2;
                    }
                    ew6[] ew6VarArr3 = ew6VarArr;
                    r5c r5cVar = new r5c(i3 + ":" + a.b, np4VarArr);
                    this.e.put(r5cVar, a);
                    r5cVarArr[i2] = r5cVar;
                    i5++;
                    i2++;
                    ew6VarArr = ew6VarArr3;
                }
            }
            this.h = new s5c(r5cVarArr);
            dw6 dw6Var = this.f;
            dw6Var.getClass();
            dw6Var.a(this);
        }
    }

    @Override // ew6
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[p74VarArr.length];
        int[] iArr3 = new int[p74VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = p74VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            rw9 rw9Var = rw9VarArr[i2];
            Integer num = rw9Var == null ? null : (Integer) identityHashMap.get(rw9Var);
            iArr2[i2] = num == null ? -1 : num.intValue();
            p74 p74Var = p74VarArr[i2];
            if (p74Var != null) {
                String str = p74Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = p74VarArr.length;
        rw9[] rw9VarArr2 = new rw9[length2];
        rw9[] rw9VarArr3 = new rw9[p74VarArr.length];
        p74[] p74VarArr2 = new p74[p74VarArr.length];
        ew6[] ew6VarArr = this.a;
        ArrayList arrayList = new ArrayList(ew6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < ew6VarArr.length) {
            int i4 = i;
            while (i4 < p74VarArr.length) {
                rw9VarArr3[i4] = iArr2[i4] == i3 ? rw9VarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    p74 p74Var2 = p74VarArr[i4];
                    p74Var2.getClass();
                    iArr = iArr2;
                    r5c r5cVar = (r5c) this.e.get(p74Var2.c());
                    r5cVar.getClass();
                    p74VarArr2[i4] = new l57(p74Var2, r5cVar);
                } else {
                    iArr = iArr2;
                    p74VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            ew6[] ew6VarArr2 = ew6VarArr;
            int i5 = i3;
            long c = ew6VarArr2[i3].c(p74VarArr2, zArr, rw9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                llb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < p74VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    rw9 rw9Var2 = rw9VarArr3[i6];
                    rw9Var2.getClass();
                    rw9VarArr2[i6] = rw9VarArr3[i6];
                    identityHashMap.put(rw9Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    u0f.p(rw9VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(ew6VarArr2[i5]);
            }
            i3 = i5 + 1;
            ew6VarArr = ew6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(rw9VarArr2, i7, rw9VarArr, i7, length2);
        this.n = (ew6[]) arrayList.toArray(new ew6[i7]);
        this.r = new or2(arrayList, gxe.b(arrayList, new q31((byte) 16)));
        return j2;
    }

    @Override // ew6
    public final void d() {
        for (ew6 ew6Var : this.a) {
            ew6Var.d();
        }
    }

    @Override // bca
    public final boolean e() {
        return this.r.e();
    }

    @Override // bca
    public final long f() {
        return this.r.f();
    }

    @Override // aca
    public final void h(bca bcaVar) {
        dw6 dw6Var = this.f;
        dw6Var.getClass();
        dw6Var.h(this);
    }

    @Override // ew6
    public final long i(long j, s2a s2aVar) {
        ew6[] ew6VarArr = this.n;
        return (ew6VarArr.length > 0 ? ew6VarArr[0] : this.a[0]).i(j, s2aVar);
    }

    @Override // ew6
    public final void k() {
        for (ew6 ew6Var : this.a) {
            ew6Var.k();
        }
    }

    @Override // ew6
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            ew6[] ew6VarArr = this.n;
            if (i >= ew6VarArr.length) {
                return l;
            }
            if (ew6VarArr[i].l(l) != l) {
                llb.g("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // ew6
    public final void m(long j) {
        for (ew6 ew6Var : this.n) {
            ew6Var.m(j);
        }
    }

    @Override // ew6
    public final long o() {
        long j;
        ew6 ew6Var;
        ew6[] ew6VarArr = this.n;
        int length = ew6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            ew6 ew6Var2 = ew6VarArr[i];
            long o = ew6Var2.o();
            if (o == j2) {
                j = j2;
                if (j3 != j && ew6Var2.l(j3) != j3) {
                    llb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                ew6[] ew6VarArr2 = this.n;
                int length2 = ew6VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (ew6Var = ew6VarArr2[i2]) == ew6Var2) {
                        break;
                    }
                    if (ew6Var.l(o) != o) {
                        llb.g("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = o;
            } else {
                j = j2;
                if (o != j3) {
                    llb.g("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // ew6
    public final void p(dw6 dw6Var, long j) {
        this.f = dw6Var;
        ArrayList arrayList = this.d;
        ew6[] ew6VarArr = this.a;
        Collections.addAll(arrayList, ew6VarArr);
        for (ew6 ew6Var : ew6VarArr) {
            ew6Var.p(this, j);
        }
    }

    @Override // ew6
    public final s5c q() {
        s5c s5cVar = this.h;
        s5cVar.getClass();
        return s5cVar;
    }

    @Override // bca
    public final boolean r(fd6 fd6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.r(fd6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ew6) arrayList.get(i)).r(fd6Var);
        }
        return false;
    }

    @Override // bca
    public final long s() {
        return this.r.s();
    }

    @Override // bca
    public final void t(long j) {
        this.r.t(j);
    }
}
