// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qk5 extends vk5 {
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
    public final ht3 q;
    public final vr5 r;
    public final vr5 s;
    public final zr5 t;
    public final long u;
    public final pk5 v;
    public final vr5 w;
    public final nk5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public qk5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, ht3 ht3Var, List list2, List list3, pk5 pk5Var, Map map, List list4, nk5 nk5Var) {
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
        this.q = ht3Var;
        this.r = vr5.q(list2);
        this.s = vr5.q(list3);
        this.t = zr5.b(map);
        this.w = vr5.q(list4);
        this.x = nk5Var;
        if (!list3.isEmpty()) {
            lk5 lk5Var = (lk5) m1i.c(list3);
            j6 = lk5Var.e + lk5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            nk5 nk5Var2 = (nk5) m1i.c(list2);
            j6 = nk5Var2.e + nk5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = pk5Var;
    }

    @Override // ri4
    public final Object a(List list) {
        return this;
    }
}
