// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sn5 extends xn5 {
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
    public final wu3 q;
    public final dv5 r;
    public final dv5 s;
    public final hv5 t;
    public final long u;
    public final rn5 v;
    public final dv5 w;
    public final pn5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public sn5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, wu3 wu3Var, List list2, List list3, rn5 rn5Var, Map map, List list4, pn5 pn5Var) {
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
        this.q = wu3Var;
        this.r = dv5.q(list2);
        this.s = dv5.q(list3);
        this.t = hv5.b(map);
        this.w = dv5.q(list4);
        this.x = pn5Var;
        if (!list3.isEmpty()) {
            nn5 nn5Var = (nn5) pph.c(list3);
            j6 = nn5Var.e + nn5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            pn5 pn5Var2 = (pn5) pph.c(list2);
            j6 = pn5Var2.e + pn5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = rn5Var;
    }

    @Override // cl4
    public final Object a(List list) {
        return this;
    }
}
