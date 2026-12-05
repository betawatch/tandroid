// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p29 extends as4 {
    public final pz9 b;
    public final rq3 c;
    public final AtomicBoolean d;

    public p29(pz9 pz9Var) {
        super(pz9Var);
        this.b = pz9Var;
        this.c = new rq3();
        this.d = new AtomicBoolean(false);
    }

    @Override // as4, j9c
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        h().a(j, i, i2, i3, i9cVar);
    }

    @Override // as4, j9c
    public final void b(l48 l48Var, int i, int i2) {
        h().b(l48Var, i, i2);
    }

    @Override // as4, j9c
    public final int c(y83 y83Var, int i, boolean z) {
        return h().c(y83Var, i, z);
    }

    @Override // as4, j9c
    public final void e(int i, l48 l48Var) {
        h().e(i, l48Var);
    }

    @Override // as4, j9c
    public final int f(y83 y83Var, int i, boolean z) {
        return h().f(y83Var, i, z);
    }

    public final j9c h() {
        return this.d.get() ? this.c : this.b;
    }
}
