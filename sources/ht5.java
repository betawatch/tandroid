// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ht5 extends mt5 {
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
    public final xx3 q;
    public final t06 r;
    public final t06 s;
    public final x06 t;
    public final long u;
    public final gt5 v;
    public final t06 w;
    public final et5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public ht5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, xx3 xx3Var, List list2, List list3, gt5 gt5Var, Map map, List list4, et5 et5Var) {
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
        this.q = xx3Var;
        this.r = t06.q(list2);
        this.s = t06.q(list3);
        this.t = x06.b(map);
        this.w = t06.q(list4);
        this.x = et5Var;
        if (!list3.isEmpty()) {
            ct5 ct5Var = (ct5) hyg.c(list3);
            j6 = ct5Var.e + ct5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            et5 et5Var2 = (et5) hyg.c(list2);
            j6 = et5Var2.e + et5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = gt5Var;
    }

    @Override // to4
    public final Object a(List list) {
        return this;
    }
}
