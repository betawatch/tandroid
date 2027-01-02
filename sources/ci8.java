// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ci8 {
    public static final c17 u = new c17(new Object());
    public final dze a;
    public final c17 b;
    public final long c;
    public final long d;
    public final int e;
    public final v54 f;
    public final boolean g;
    public final m8f h;
    public final hm6 i;
    public final List j;
    public final c17 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final di8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ci8(dze dzeVar, c17 c17Var, long j, long j2, int i, v54 v54Var, boolean z, m8f m8fVar, hm6 hm6Var, List list, c17 c17Var2, boolean z2, int i2, int i3, di8 di8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = dzeVar;
        this.b = c17Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = v54Var;
        this.g = z;
        this.h = m8fVar;
        this.i = hm6Var;
        this.j = list;
        this.k = c17Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = di8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ci8 k(hm6 hm6Var) {
        zye zyeVar = dze.a;
        m8f m8fVar = m8f.d;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        di8 di8Var = di8.d;
        c17 c17Var = u;
        return new ci8(zyeVar, c17Var, -9223372036854775807L, 0L, 1, null, false, m8fVar, hm6Var, da9Var, c17Var, false, 1, 0, di8Var, 0L, 0L, 0L, 0L, false);
    }

    public final ci8 a() {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final ci8 b(boolean z) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 c(c17 c17Var) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, c17Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 d(c17 c17Var, long j, long j2, long j3, long j4, m8f m8fVar, hm6 hm6Var, List list) {
        return new ci8(this.a, c17Var, j2, j3, this.e, this.f, this.g, m8fVar, hm6Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final ci8 e(int i, int i2, boolean z) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 f(v54 v54Var) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, v54Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 g(di8 di8Var) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, di8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 h(int i) {
        return new ci8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final ci8 i(boolean z) {
        return new ci8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final ci8 j(dze dzeVar) {
        return new ci8(dzeVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long l() {
        long j;
        long j2;
        if (!m()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return ojf.X(ojf.n0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
