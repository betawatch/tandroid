// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p49 extends rt4 {
    public final d1a b;
    public final es3 c;
    public final AtomicBoolean d;

    public p49(d1a d1aVar) {
        super(d1aVar);
        this.b = d1aVar;
        this.c = new es3();
        this.d = new AtomicBoolean(false);
    }

    @Override // rt4, axe
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        h().a(j, i, i2, i3, zweVar);
    }

    @Override // rt4, axe
    public final void b(z68 z68Var, int i, int i2) {
        h().b(z68Var, i, i2);
    }

    @Override // rt4, axe
    public final int c(z83 z83Var, int i, boolean z) {
        return h().c(z83Var, i, z);
    }

    @Override // rt4, axe
    public final void e(int i, z68 z68Var) {
        h().e(i, z68Var);
    }

    @Override // rt4, axe
    public final int f(z83 z83Var, int i, boolean z) {
        return h().f(z83Var, i, z);
    }

    public final axe h() {
        return this.d.get() ? this.c : this.b;
    }
}
