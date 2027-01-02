// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g47 implements hv6, gv6 {
    public final hv6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public gv6 f;
    public m8f h;
    public hv6[] n;
    public uq2 r;

    public g47(qh7 qh7Var, long[] jArr, hv6... hv6VarArr) {
        this.a = hv6VarArr;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        this.r = new uq2(da9Var, da9Var);
        this.c = new IdentityHashMap();
        this.n = new hv6[0];
        this.b = new boolean[hv6VarArr.length];
        for (int i = 0; i < hv6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new tye(hv6VarArr[i], j);
            }
        }
    }

    @Override // gv6
    public final void a(hv6 hv6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(hv6Var);
        if (arrayList.isEmpty()) {
            hv6[] hv6VarArr = this.a;
            int i = 0;
            for (hv6 hv6Var2 : hv6VarArr) {
                i += hv6Var2.r().a;
            }
            l8f[] l8fVarArr = new l8f[i];
            int i2 = 0;
            for (int i3 = 0; i3 < hv6VarArr.length; i3++) {
                m8f r = hv6VarArr[i3].r();
                int i4 = r.a;
                int i5 = 0;
                while (i5 < i4) {
                    l8f a = r.a(i5);
                    int i6 = a.a;
                    wo4[] wo4VarArr = new wo4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        wo4 wo4Var = a.d[i7];
                        vo4 a2 = wo4Var.a();
                        String str = wo4Var.n;
                        hv6[] hv6VarArr2 = hv6VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = wo4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        wo4VarArr[i7] = new wo4(a2);
                        i7++;
                        hv6VarArr = hv6VarArr2;
                    }
                    hv6[] hv6VarArr3 = hv6VarArr;
                    l8f l8fVar = new l8f(i3 + ":" + a.b, wo4VarArr);
                    this.e.put(l8fVar, a);
                    l8fVarArr[i2] = l8fVar;
                    i5++;
                    i2++;
                    hv6VarArr = hv6VarArr3;
                }
            }
            this.h = new m8f(l8fVarArr);
            gv6 gv6Var = this.f;
            gv6Var.getClass();
            gv6Var.a(this);
        }
    }

    @Override // hv6
    public final long b(long j) {
        boolean z = true;
        for (hv6 hv6Var : this.a) {
            z &= hv6Var.b(j) == j;
        }
        if (z) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override // o7a
    public final boolean d() {
        return this.r.d();
    }

    @Override // hv6
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[z64VarArr.length];
        int[] iArr3 = new int[z64VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = z64VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            ss9 ss9Var = ss9VarArr[i2];
            Integer num = ss9Var == null ? null : (Integer) identityHashMap.get(ss9Var);
            iArr2[i2] = num == null ? -1 : num.intValue();
            z64 z64Var = z64VarArr[i2];
            if (z64Var != null) {
                String str = z64Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = z64VarArr.length;
        ss9[] ss9VarArr2 = new ss9[length2];
        ss9[] ss9VarArr3 = new ss9[z64VarArr.length];
        z64[] z64VarArr2 = new z64[z64VarArr.length];
        hv6[] hv6VarArr = this.a;
        ArrayList arrayList = new ArrayList(hv6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < hv6VarArr.length) {
            int i4 = i;
            while (i4 < z64VarArr.length) {
                ss9VarArr3[i4] = iArr2[i4] == i3 ? ss9VarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    z64 z64Var2 = z64VarArr[i4];
                    z64Var2.getClass();
                    iArr = iArr2;
                    l8f l8fVar = (l8f) this.e.get(z64Var2.c());
                    l8fVar.getClass();
                    z64VarArr2[i4] = new f47(z64Var2, l8fVar);
                } else {
                    iArr = iArr2;
                    z64VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            hv6[] hv6VarArr2 = hv6VarArr;
            int i5 = i3;
            long f = hv6VarArr2[i3].f(z64VarArr2, zArr, ss9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = f;
            } else if (f != j2) {
                fce.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < z64VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    ss9 ss9Var2 = ss9VarArr3[i6];
                    ss9Var2.getClass();
                    ss9VarArr2[i6] = ss9VarArr3[i6];
                    identityHashMap.put(ss9Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    d7i.q(ss9VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(hv6VarArr2[i5]);
            }
            i3 = i5 + 1;
            hv6VarArr = hv6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ss9VarArr2, i7, ss9VarArr, i7, length2);
        this.n = (hv6[]) arrayList.toArray(new hv6[i7]);
        this.r = new uq2(arrayList, z2i.b(arrayList, new p41((byte) 16)));
        return j2;
    }

    @Override // hv6
    public final void g() {
        for (hv6 hv6Var : this.a) {
            hv6Var.g();
        }
    }

    @Override // o7a
    public final long h() {
        return this.r.h();
    }

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        hv6[] hv6VarArr = this.n;
        return (hv6VarArr.length > 0 ? hv6VarArr[0] : this.a[0]).i(j, ry9Var);
    }

    @Override // hv6
    public final void k() {
        for (hv6 hv6Var : this.a) {
            hv6Var.k();
        }
    }

    @Override // hv6
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            hv6[] hv6VarArr = this.n;
            if (i >= hv6VarArr.length) {
                return l;
            }
            if (hv6VarArr[i].l(l) != l) {
                fce.b("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // hv6
    public final void m(long j) {
        for (hv6 hv6Var : this.n) {
            hv6Var.m(j);
        }
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        gv6 gv6Var = this.f;
        gv6Var.getClass();
        gv6Var.n(this);
    }

    @Override // hv6
    public final long p() {
        long j;
        hv6 hv6Var;
        hv6[] hv6VarArr = this.n;
        int length = hv6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            hv6 hv6Var2 = hv6VarArr[i];
            long p = hv6Var2.p();
            if (p == j2) {
                j = j2;
                if (j3 != j && hv6Var2.l(j3) != j3) {
                    fce.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                hv6[] hv6VarArr2 = this.n;
                int length2 = hv6VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (hv6Var = hv6VarArr2[i2]) == hv6Var2) {
                        break;
                    }
                    if (hv6Var.l(p) != p) {
                        fce.b("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = p;
            } else {
                j = j2;
                if (p != j3) {
                    fce.b("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.f = gv6Var;
        ArrayList arrayList = this.d;
        hv6[] hv6VarArr = this.a;
        Collections.addAll(arrayList, hv6VarArr);
        for (hv6 hv6Var : hv6VarArr) {
            hv6Var.q(this, j);
        }
    }

    @Override // hv6
    public final m8f r() {
        m8f m8fVar = this.h;
        m8fVar.getClass();
        return m8fVar;
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.s(gc6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hv6) arrayList.get(i)).s(gc6Var);
        }
        return false;
    }

    @Override // o7a
    public final long t() {
        return this.r.t();
    }

    @Override // o7a
    public final void u(long j) {
        this.r.u(j);
    }
}
