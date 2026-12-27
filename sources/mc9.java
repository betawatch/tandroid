// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mc9 extends px4 {
    public final t9a b;
    public final ev3 c;
    public final AtomicBoolean d;

    public mc9(t9a t9aVar) {
        super(t9aVar);
        this.b = t9aVar;
        this.c = new ev3();
        this.d = new AtomicBoolean(false);
    }

    @Override // px4, m4e
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
        h().a(j, i, i2, i3, l4eVar);
    }

    @Override // px4, m4e
    public final void b(td8 td8Var, int i, int i2) {
        h().b(td8Var, i, i2);
    }

    @Override // px4, m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        return h().c(vb3Var, i, z);
    }

    @Override // px4, m4e
    public final void e(int i, td8 td8Var) {
        h().e(i, td8Var);
    }

    @Override // px4, m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return h().f(vb3Var, i, z);
    }

    public final m4e h() {
        return this.d.get() ? this.c : this.b;
    }
}
