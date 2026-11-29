// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ny8 extends bq4 {
    public final rv9 b;
    public final wp3 c;
    public final AtomicBoolean d;

    public ny8(rv9 rv9Var) {
        super(rv9Var);
        this.b = rv9Var;
        this.c = new wp3();
        this.d = new AtomicBoolean(false);
    }

    @Override // bq4, y4c
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        h().a(j, i, i2, i3, x4cVar);
    }

    @Override // bq4, y4c
    public final void b(n08 n08Var, int i, int i2) {
        h().b(n08Var, i, i2);
    }

    @Override // bq4, y4c
    public final int c(h83 h83Var, int i, boolean z) {
        return h().c(h83Var, i, z);
    }

    @Override // bq4, y4c
    public final void e(int i, n08 n08Var) {
        h().e(i, n08Var);
    }

    @Override // bq4, y4c
    public final int f(h83 h83Var, int i, boolean z) {
        return h().f(h83Var, i, z);
    }

    public final y4c h() {
        return this.d.get() ? this.c : this.b;
    }
}
