// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a19 extends er4 {
    public final yw9 b;
    public final pq3 c;
    public final AtomicBoolean d;

    public a19(yw9 yw9Var) {
        super(yw9Var);
        this.b = yw9Var;
        this.c = new pq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // er4, m8f
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        h().a(j, i, i2, i3, l8fVar);
    }

    @Override // er4, m8f
    public final void b(h48 h48Var, int i, int i2) {
        h().b(h48Var, i, i2);
    }

    @Override // er4, m8f
    public final int c(l73 l73Var, int i, boolean z) {
        return h().c(l73Var, i, z);
    }

    @Override // er4, m8f
    public final void e(int i, h48 h48Var) {
        h().e(i, h48Var);
    }

    @Override // er4, m8f
    public final int f(l73 l73Var, int i, boolean z) {
        return h().f(l73Var, i, z);
    }

    public final m8f h() {
        return this.d.get() ? this.c : this.b;
    }
}
