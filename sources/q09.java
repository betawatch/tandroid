// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q09 extends yq4 {
    public final rx9 b;
    public final wp3 c;
    public final AtomicBoolean d;

    public q09(rx9 rx9Var) {
        super(rx9Var);
        this.b = rx9Var;
        this.c = new wp3();
        this.d = new AtomicBoolean(false);
    }

    @Override // yq4, a7c
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        h().a(j, i, i2, i3, z6cVar);
    }

    @Override // yq4, a7c
    public final void b(m28 m28Var, int i, int i2) {
        h().b(m28Var, i, i2);
    }

    @Override // yq4, a7c
    public final int c(f83 f83Var, int i, boolean z) {
        return h().c(f83Var, i, z);
    }

    @Override // yq4, a7c
    public final void e(int i, m28 m28Var) {
        h().e(i, m28Var);
    }

    @Override // yq4, a7c
    public final int f(f83 f83Var, int i, boolean z) {
        return h().f(f83Var, i, z);
    }

    public final a7c h() {
        return this.d.get() ? this.c : this.b;
    }
}
