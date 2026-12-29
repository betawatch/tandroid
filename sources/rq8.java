// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rq8 extends dqe {
    public static final Object j = new Object();
    public final u07 e;
    public final boolean f;
    public final boolean g;
    public final o07 h;
    public final long i;

    public rq8(sq8 sq8Var) {
        this.e = sq8Var.u();
        this.f = sq8Var.c0();
        this.g = sq8Var.u0();
        this.h = sq8Var.P0() ? o07.f : null;
        this.i = lbf.X(sq8Var.z());
    }

    @Override // dqe
    public final int b(Object obj) {
        return j != obj ? -1 : 0;
    }

    @Override // dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        fa faVar = fa.c;
        Object obj = j;
        aqeVar.h(obj, obj, 0, this.i, 0L, false);
        return aqeVar;
    }

    @Override // dqe
    public final int h() {
        return 1;
    }

    @Override // dqe
    public final Object l(int i) {
        return j;
    }

    @Override // dqe
    public final cqe m(int i, cqe cqeVar, long j2) {
        cqeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        cqeVar.j = false;
        return cqeVar;
    }

    @Override // dqe
    public final int o() {
        return 1;
    }
}
