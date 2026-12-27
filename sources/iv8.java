// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iv8 {
    public static final jc7 u = new jc7(new Object());
    public final nud a;
    public final jc7 b;
    public final long c;
    public final long d;
    public final int e;
    public final bd4 f;
    public final boolean g;
    public final j4e h;
    public final s4e i;
    public final List j;
    public final jc7 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final jv8 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public iv8(nud nudVar, jc7 jc7Var, long j, long j2, int i, bd4 bd4Var, boolean z, j4e j4eVar, s4e s4eVar, List list, jc7 jc7Var2, boolean z2, int i2, int i3, jv8 jv8Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = nudVar;
        this.b = jc7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = bd4Var;
        this.g = z;
        this.h = j4eVar;
        this.i = s4eVar;
        this.j = list;
        this.k = jc7Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = jv8Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static iv8 k(s4e s4eVar) {
        jud judVar = nud.a;
        j4e j4eVar = j4e.d;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        jv8 jv8Var = jv8.d;
        jc7 jc7Var = u;
        return new iv8(judVar, jc7Var, -9223372036854775807L, 0L, 1, null, false, j4eVar, s4eVar, up9Var, jc7Var, false, 1, 0, jv8Var, 0L, 0L, 0L, 0L, false);
    }

    public final iv8 a() {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, l(), SystemClock.elapsedRealtime(), this.p);
    }

    public final iv8 b(boolean z) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 c(jc7 jc7Var) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, jc7Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 d(jc7 jc7Var, long j, long j2, long j3, long j4, j4e j4eVar, s4e s4eVar, List list) {
        return new iv8(this.a, jc7Var, j2, j3, this.e, this.f, this.g, j4eVar, s4eVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final iv8 e(int i, int i2, boolean z) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 f(bd4 bd4Var) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, bd4Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 g(jv8 jv8Var) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, jv8Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 h(int i) {
        return new iv8(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final iv8 i(boolean z) {
        return new iv8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public final iv8 j(nud nudVar) {
        return new iv8(nudVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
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
        return ufe.X(ufe.n0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean m() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
