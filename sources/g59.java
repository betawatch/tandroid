// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g59 extends ws4 {
    public final y1a b;
    public final pr3 c;
    public final AtomicBoolean d;

    public g59(y1a y1aVar) {
        super(y1aVar);
        this.b = y1aVar;
        this.c = new pr3();
        this.d = new AtomicBoolean(false);
    }

    @Override // ws4, hcc
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
        h().a(j, i, i2, i3, gccVar);
    }

    @Override // ws4, hcc
    public final void b(v68 v68Var, int i, int i2) {
        h().b(v68Var, i, i2);
    }

    @Override // ws4, hcc
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override // ws4, hcc
    public final void e(int i, v68 v68Var) {
        h().e(i, v68Var);
    }

    @Override // ws4, hcc
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final hcc h() {
        return this.d.get() ? this.c : this.b;
    }
}
