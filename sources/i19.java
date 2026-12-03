// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i19 extends sr4 {
    public final iy9 b;
    public final rq3 c;
    public final AtomicBoolean d;

    public i19(iy9 iy9Var) {
        super(iy9Var);
        this.b = iy9Var;
        this.c = new rq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // sr4, v7c
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        h().a(j, i, i2, i3, u7cVar);
    }

    @Override // sr4, v7c
    public final void b(d38 d38Var, int i, int i2) {
        h().b(d38Var, i, i2);
    }

    @Override // sr4, v7c
    public final int c(z83 z83Var, int i, boolean z) {
        return h().c(z83Var, i, z);
    }

    @Override // sr4, v7c
    public final void e(int i, d38 d38Var) {
        h().e(i, d38Var);
    }

    @Override // sr4, v7c
    public final int f(z83 z83Var, int i, boolean z) {
        return h().f(z83Var, i, z);
    }

    public final v7c h() {
        return this.d.get() ? this.c : this.b;
    }
}
