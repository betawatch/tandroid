// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class e59 extends ws4 {
    public final w1a b;
    public final pr3 c;
    public final AtomicBoolean d;

    public e59(w1a w1aVar) {
        super(w1aVar);
        this.b = w1aVar;
        this.c = new pr3();
        this.d = new AtomicBoolean(false);
    }

    @Override // ws4, fcc
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        h().a(j, i, i2, i3, eccVar);
    }

    @Override // ws4, fcc
    public final void b(t68 t68Var, int i, int i2) {
        h().b(t68Var, i, i2);
    }

    @Override // ws4, fcc
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override // ws4, fcc
    public final void e(int i, t68 t68Var) {
        h().e(i, t68Var);
    }

    @Override // ws4, fcc
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final fcc h() {
        return this.d.get() ? this.c : this.b;
    }
}
