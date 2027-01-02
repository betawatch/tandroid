// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class si5 extends xi5 {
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
    public final xr3 q;
    public final xp5 r;
    public final xp5 s;
    public final bq5 t;
    public final long u;
    public final ri5 v;
    public final xp5 w;
    public final pi5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public si5(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, xr3 xr3Var, List list2, List list3, ri5 ri5Var, Map map, List list4, pi5 pi5Var) {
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
        this.q = xr3Var;
        this.r = xp5.q(list2);
        this.s = xp5.q(list3);
        this.t = bq5.b(map);
        this.w = xp5.q(list4);
        this.x = pi5Var;
        if (!list3.isEmpty()) {
            ni5 ni5Var = (ni5) p1i.c(list3);
            j6 = ni5Var.e + ni5Var.c;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            pi5 pi5Var2 = (pi5) p1i.c(list2);
            j6 = pi5Var2.e + pi5Var2.c;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = ri5Var;
    }

    @Override // zg4
    public final Object a(List list) {
        return this;
    }
}
