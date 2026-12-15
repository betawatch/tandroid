// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rn5 extends wn5 {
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
    public final hu3 q;
    public final bv5 r;
    public final bv5 s;
    public final fv5 t;
    public final long u;
    public final qn5 v;
    public final bv5 w;
    public final on5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public rn5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, hu3 hu3Var, List list2, List list3, qn5 qn5Var, Map map, List list4, on5 on5Var) {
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
        this.q = hu3Var;
        this.r = bv5.q(list2);
        this.s = bv5.q(list3);
        this.t = fv5.b(map);
        this.w = bv5.q(list4);
        this.x = on5Var;
        if (!list3.isEmpty()) {
            mn5 mn5Var = (mn5) p1f.b(list3);
            j6 = mn5Var.e + mn5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            on5 on5Var2 = (on5) p1f.b(list2);
            j6 = on5Var2.e + on5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = qn5Var;
    }

    @Override // hk4
    public final Object a(List list) {
        return this;
    }
}
