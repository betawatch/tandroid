// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uf7 implements o67, n67 {
    public final o67[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public n67 f;
    public j4e h;
    public o67[] n;
    public tv2 r;

    public uf7(yn2 yn2Var, long[] jArr, o67... o67VarArr) {
        this.a = o67VarArr;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.r = new tv2(up9Var, up9Var);
        this.c = new IdentityHashMap();
        this.n = new o67[0];
        this.b = new boolean[o67VarArr.length];
        for (int i = 0; i < o67VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new dud(o67VarArr[i], j);
            }
        }
    }

    @Override // o67
    public final long c(long j) {
        boolean z = true;
        for (o67 o67Var : this.a) {
            z &= o67Var.c(j) == j;
        }
        if (z) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        n67 n67Var = this.f;
        n67Var.getClass();
        n67Var.c0(this);
    }

    @Override // o67
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[fe4VarArr.length];
        int[] iArr3 = new int[fe4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = fe4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            v9a v9aVar = v9aVarArr[i2];
            Integer num = v9aVar == null ? null : (Integer) identityHashMap.get(v9aVar);
            iArr2[i2] = num == null ? -1 : num.intValue();
            fe4 fe4Var = fe4VarArr[i2];
            if (fe4Var != null) {
                String str = fe4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = fe4VarArr.length;
        v9a[] v9aVarArr2 = new v9a[length2];
        v9a[] v9aVarArr3 = new v9a[fe4VarArr.length];
        fe4[] fe4VarArr2 = new fe4[fe4VarArr.length];
        o67[] o67VarArr = this.a;
        ArrayList arrayList = new ArrayList(o67VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < o67VarArr.length) {
            int i4 = i;
            while (i4 < fe4VarArr.length) {
                v9aVarArr3[i4] = iArr2[i4] == i3 ? v9aVarArr[i4] : null;
                if (iArr3[i4] == i3) {
                    fe4 fe4Var2 = fe4VarArr[i4];
                    fe4Var2.getClass();
                    iArr = iArr2;
                    i4e i4eVar = (i4e) this.e.get(fe4Var2.c());
                    i4eVar.getClass();
                    fe4VarArr2[i4] = new tf7(fe4Var2, i4eVar);
                } else {
                    iArr = iArr2;
                    fe4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            o67[] o67VarArr2 = o67VarArr;
            int i5 = i3;
            long e = o67VarArr2[i3].e(fe4VarArr2, zArr, v9aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                ujd.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < fe4VarArr.length; i6++) {
                if (iArr3[i6] == i5) {
                    v9a v9aVar2 = v9aVarArr3[i6];
                    v9aVar2.getClass();
                    v9aVarArr2[i6] = v9aVarArr3[i6];
                    identityHashMap.put(v9aVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    v2h.q(v9aVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(o67VarArr2[i5]);
            }
            i3 = i5 + 1;
            o67VarArr = o67VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(v9aVarArr2, i7, v9aVarArr, i7, length2);
        this.n = (o67[]) arrayList.toArray(new o67[i7]);
        this.r = new tv2(arrayList, wyg.b(arrayList, new i61((byte) 16)));
        return j2;
    }

    @Override // spa
    public final boolean f() {
        return this.r.f();
    }

    @Override // o67
    public final void g() {
        for (o67 o67Var : this.a) {
            o67Var.g();
        }
    }

    @Override // spa
    public final long h() {
        return this.r.h();
    }

    @Override // o67
    public final long i(long j, cga cgaVar) {
        o67[] o67VarArr = this.n;
        return (o67VarArr.length > 0 ? o67VarArr[0] : this.a[0]).i(j, cgaVar);
    }

    @Override // o67
    public final void k() {
        for (o67 o67Var : this.a) {
            o67Var.k();
        }
    }

    @Override // o67
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            o67[] o67VarArr = this.n;
            if (i >= o67VarArr.length) {
                return l;
            }
            if (o67VarArr[i].l(l) != l) {
                ujd.b("Unexpected child seekToUs result.");
                return 0L;
            }
            i++;
        }
    }

    @Override // o67
    public final void m(long j) {
        for (o67 o67Var : this.n) {
            o67Var.m(j);
        }
    }

    @Override // o67
    public final long o() {
        long j;
        o67 o67Var;
        o67[] o67VarArr = this.n;
        int length = o67VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            o67 o67Var2 = o67VarArr[i];
            long o = o67Var2.o();
            if (o == j2) {
                j = j2;
                if (j3 != j && o67Var2.l(j3) != j3) {
                    ujd.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else if (j3 == j2) {
                o67[] o67VarArr2 = this.n;
                int length2 = o67VarArr2.length;
                int i2 = 0;
                while (true) {
                    j = j2;
                    if (i2 >= length2 || (o67Var = o67VarArr2[i2]) == o67Var2) {
                        break;
                    }
                    if (o67Var.l(o) != o) {
                        ujd.b("Unexpected child seekToUs result.");
                        return 0L;
                    }
                    i2++;
                    j2 = j;
                }
                j3 = o;
            } else {
                j = j2;
                if (o != j3) {
                    ujd.b("Conflicting discontinuities.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.f = n67Var;
        ArrayList arrayList = this.d;
        o67[] o67VarArr = this.a;
        Collections.addAll(arrayList, o67VarArr);
        for (o67 o67Var : o67VarArr) {
            o67Var.q(this, j);
        }
    }

    @Override // o67
    public final j4e r() {
        j4e j4eVar = this.h;
        j4eVar.getClass();
        return j4eVar;
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return this.r.s(wn6Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((o67) arrayList.get(i)).s(wn6Var);
        }
        return false;
    }

    @Override // spa
    public final long t() {
        return this.r.t();
    }

    @Override // spa
    public final void v(long j) {
        this.r.v(j);
    }

    @Override // n67
    public final void w(o67 o67Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(o67Var);
        if (arrayList.isEmpty()) {
            o67[] o67VarArr = this.a;
            int i = 0;
            for (o67 o67Var2 : o67VarArr) {
                i += o67Var2.r().a;
            }
            i4e[] i4eVarArr = new i4e[i];
            int i2 = 0;
            for (int i3 = 0; i3 < o67VarArr.length; i3++) {
                j4e r = o67VarArr[i3].r();
                int i4 = r.a;
                int i5 = 0;
                while (i5 < i4) {
                    i4e a = r.a(i5);
                    int i6 = a.a;
                    bx4[] bx4VarArr = new bx4[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        bx4 bx4Var = a.d[i7];
                        ax4 a2 = bx4Var.a();
                        String str = bx4Var.n;
                        o67[] o67VarArr2 = o67VarArr;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str2 = bx4Var.a;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        a2.a = sb.toString();
                        if (str != null) {
                            a2.m = i3 + ":" + str;
                        }
                        bx4VarArr[i7] = new bx4(a2);
                        i7++;
                        o67VarArr = o67VarArr2;
                    }
                    o67[] o67VarArr3 = o67VarArr;
                    i4e i4eVar = new i4e(i3 + ":" + a.b, bx4VarArr);
                    this.e.put(i4eVar, a);
                    i4eVarArr[i2] = i4eVar;
                    i5++;
                    i2++;
                    o67VarArr = o67VarArr3;
                }
            }
            this.h = new j4e(i4eVarArr);
            n67 n67Var = this.f;
            n67Var.getClass();
            n67Var.w(this);
        }
    }
}
