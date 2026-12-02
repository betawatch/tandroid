// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i19 extends rr4 {
    public final iy9 b;
    public final qq3 c;
    public final AtomicBoolean d;

    public i19(iy9 iy9Var) {
        super(iy9Var);
        this.b = iy9Var;
        this.c = new qq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // rr4, v7c
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        h().a(j, i, i2, i3, u7cVar);
    }

    @Override // rr4, v7c
    public final void b(d38 d38Var, int i, int i2) {
        h().b(d38Var, i, i2);
    }

    @Override // rr4, v7c
    public final int c(y83 y83Var, int i, boolean z) {
        return h().c(y83Var, i, z);
    }

    @Override // rr4, v7c
    public final void e(int i, d38 d38Var) {
        h().e(i, d38Var);
    }

    @Override // rr4, v7c
    public final int f(y83 y83Var, int i, boolean z) {
        return h().f(y83Var, i, z);
    }

    public final v7c h() {
        return this.d.get() ? this.c : this.b;
    }
}
