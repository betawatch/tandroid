// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h19 extends qr4 {
    public final hy9 b;
    public final qq3 c;
    public final AtomicBoolean d;

    public h19(hy9 hy9Var) {
        super(hy9Var);
        this.b = hy9Var;
        this.c = new qq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // qr4, u7c
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        h().a(j, i, i2, i3, t7cVar);
    }

    @Override // qr4, u7c
    public final void b(c38 c38Var, int i, int i2) {
        h().b(c38Var, i, i2);
    }

    @Override // qr4, u7c
    public final int c(y83 y83Var, int i, boolean z) {
        return h().c(y83Var, i, z);
    }

    @Override // qr4, u7c
    public final void e(int i, c38 c38Var) {
        h().e(i, c38Var);
    }

    @Override // qr4, u7c
    public final int f(y83 y83Var, int i, boolean z) {
        return h().f(y83Var, i, z);
    }

    public final u7c h() {
        return this.d.get() ? this.c : this.b;
    }
}
