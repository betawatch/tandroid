// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qt5 extends vt5 {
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
    public final dy3 q;
    public final b16 r;
    public final b16 s;
    public final f16 t;
    public final long u;
    public final pt5 v;
    public final b16 w;
    public final nt5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public qt5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, dy3 dy3Var, List list2, List list3, pt5 pt5Var, Map map, List list4, nt5 nt5Var) {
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
        this.q = dy3Var;
        this.r = b16.q(list2);
        this.s = b16.q(list3);
        this.t = f16.b(map);
        this.w = b16.q(list4);
        this.x = nt5Var;
        if (!list3.isEmpty()) {
            lt5 lt5Var = (lt5) xef.c(list3);
            j6 = lt5Var.e + lt5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            nt5 nt5Var2 = (nt5) xef.c(list2);
            j6 = nt5Var2.e + nt5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = pt5Var;
    }

    @Override // cp4
    public final Object a(List list) {
        return this;
    }
}
