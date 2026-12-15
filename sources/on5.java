// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class on5 extends tn5 {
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
    public final gu3 q;
    public final yu5 r;
    public final yu5 s;
    public final cv5 t;
    public final long u;
    public final nn5 v;
    public final yu5 w;
    public final ln5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public on5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, gu3 gu3Var, List list2, List list3, nn5 nn5Var, Map map, List list4, ln5 ln5Var) {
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
        this.q = gu3Var;
        this.r = yu5.q(list2);
        this.s = yu5.q(list3);
        this.t = cv5.b(map);
        this.w = yu5.q(list4);
        this.x = ln5Var;
        if (!list3.isEmpty()) {
            jn5 jn5Var = (jn5) l1f.b(list3);
            j6 = jn5Var.e + jn5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            ln5 ln5Var2 = (ln5) l1f.b(list2);
            j6 = ln5Var2.e + ln5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = nn5Var;
    }

    @Override // gk4
    public final Object a(List list) {
        return this;
    }
}
