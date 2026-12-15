// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a59 extends ts4 {
    public final s1a b;
    public final mr3 c;
    public final AtomicBoolean d;

    public a59(s1a s1aVar) {
        super(s1aVar);
        this.b = s1aVar;
        this.c = new mr3();
        this.d = new AtomicBoolean(false);
    }

    @Override // ts4, wbc
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        h().a(j, i, i2, i3, vbcVar);
    }

    @Override // ts4, wbc
    public final void b(p68 p68Var, int i, int i2) {
        h().b(p68Var, i, i2);
    }

    @Override // ts4, wbc
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override // ts4, wbc
    public final void e(int i, p68 p68Var) {
        h().e(i, p68Var);
    }

    @Override // ts4, wbc
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final wbc h() {
        return this.d.get() ? this.c : this.b;
    }
}
