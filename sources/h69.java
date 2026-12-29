// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h69 extends st4 {
    public final w2a b;
    public final fs3 c;
    public final AtomicBoolean d;

    public h69(w2a w2aVar) {
        super(w2aVar);
        this.b = w2aVar;
        this.c = new fs3();
        this.d = new AtomicBoolean(false);
    }

    @Override // st4, e0f
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        h().a(j, i, i2, i3, d0fVar);
    }

    @Override // st4, e0f
    public final void b(r88 r88Var, int i, int i2) {
        h().b(r88Var, i, i2);
    }

    @Override // st4, e0f
    public final int c(a93 a93Var, int i, boolean z) {
        return h().c(a93Var, i, z);
    }

    @Override // st4, e0f
    public final void e(int i, r88 r88Var) {
        h().e(i, r88Var);
    }

    @Override // st4, e0f
    public final int f(a93 a93Var, int i, boolean z) {
        return h().f(a93Var, i, z);
    }

    public final e0f h() {
        return this.d.get() ? this.c : this.b;
    }
}
