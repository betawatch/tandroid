// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r09 extends xq4 {
    public final sx9 b;
    public final vp3 c;
    public final AtomicBoolean d;

    public r09(sx9 sx9Var) {
        super(sx9Var);
        this.b = sx9Var;
        this.c = new vp3();
        this.d = new AtomicBoolean(false);
    }

    @Override // xq4, c7c
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        h().a(j, i, i2, i3, b7cVar);
    }

    @Override // xq4, c7c
    public final void b(n28 n28Var, int i, int i2) {
        h().b(n28Var, i, i2);
    }

    @Override // xq4, c7c
    public final int c(f83 f83Var, int i, boolean z) {
        return h().c(f83Var, i, z);
    }

    @Override // xq4, c7c
    public final void e(int i, n28 n28Var) {
        h().e(i, n28Var);
    }

    @Override // xq4, c7c
    public final int f(f83 f83Var, int i, boolean z) {
        return h().f(f83Var, i, z);
    }

    public final c7c h() {
        return this.d.get() ? this.c : this.b;
    }
}
