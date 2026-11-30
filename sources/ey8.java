// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ey8 extends wp4 {
    public final hv9 b;
    public final zo3 c;
    public final AtomicBoolean d;

    public ey8(hv9 hv9Var) {
        super(hv9Var);
        this.b = hv9Var;
        this.c = new zo3();
        this.d = new AtomicBoolean(false);
    }

    @Override // wp4, o4c
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        h().a(j, i, i2, i3, n4cVar);
    }

    @Override // wp4, o4c
    public final void b(b08 b08Var, int i, int i2) {
        h().b(b08Var, i, i2);
    }

    @Override // wp4, o4c
    public final int c(i73 i73Var, int i, boolean z) {
        return h().c(i73Var, i, z);
    }

    @Override // wp4, o4c
    public final void e(int i, b08 b08Var) {
        h().e(i, b08Var);
    }

    @Override // wp4, o4c
    public final int f(i73 i73Var, int i, boolean z) {
        return h().f(i73Var, i, z);
    }

    public final o4c h() {
        return this.d.get() ? this.c : this.b;
    }
}
