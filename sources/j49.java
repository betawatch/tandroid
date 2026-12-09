// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j49 extends is4 {
    public final v0a b;
    public final zq3 c;
    public final AtomicBoolean d;

    public j49(v0a v0aVar) {
        super(v0aVar);
        this.b = v0aVar;
        this.c = new zq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // is4, jac
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        h().a(j, i, i2, i3, iacVar);
    }

    @Override // is4, jac
    public final void b(z58 z58Var, int i, int i2) {
        h().b(z58Var, i, i2);
    }

    @Override // is4, jac
    public final int c(i93 i93Var, int i, boolean z) {
        return h().c(i93Var, i, z);
    }

    @Override // is4, jac
    public final void e(int i, z58 z58Var) {
        h().e(i, z58Var);
    }

    @Override // is4, jac
    public final int f(i93 i93Var, int i, boolean z) {
        return h().f(i93Var, i, z);
    }

    public final jac h() {
        return this.d.get() ? this.c : this.b;
    }
}
