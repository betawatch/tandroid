// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ft5 extends kt5 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final wx3 q;
    public final r06 r;
    public final r06 s;
    public final v06 t;
    public final long u;
    public final et5 v;
    public final r06 w;
    public final ct5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public ft5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, wx3 wx3Var, List list2, List list3, et5 et5Var, Map map, List list4, ct5 ct5Var) {
        super(str, list, z3);
        long j6;
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = wx3Var;
        this.r = r06.q(list2);
        this.s = r06.q(list3);
        this.t = v06.b(map);
        this.w = r06.q(list4);
        this.x = ct5Var;
        if (!list3.isEmpty()) {
            at5 at5Var = (at5) hxg.c(list3);
            j6 = at5Var.e + at5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            ct5 ct5Var2 = (ct5) hxg.c(list2);
            j6 = ct5Var2.e + ct5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = et5Var;
    }

    @Override // so4
    public final Object a(List list) {
        return this;
    }
}
