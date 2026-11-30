// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ij5 extends nj5 {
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
    public final ur3 q;
    public final sq5 r;
    public final sq5 s;
    public final wq5 t;
    public final long u;
    public final hj5 v;
    public final sq5 w;
    public final fj5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public ij5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, ur3 ur3Var, List list2, List list3, hj5 hj5Var, Map map, List list4, fj5 fj5Var) {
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
        this.q = ur3Var;
        this.r = sq5.q(list2);
        this.s = sq5.q(list3);
        this.t = wq5.b(map);
        this.w = sq5.q(list4);
        this.x = fj5Var;
        if (!list3.isEmpty()) {
            dj5 dj5Var = (dj5) wue.b(list3);
            j6 = dj5Var.e + dj5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            fj5 fj5Var2 = (fj5) wue.b(list2);
            j6 = fj5Var2.e + fj5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = hj5Var;
    }

    @Override // jh4
    public final Object a(List list) {
        return this;
    }
}
