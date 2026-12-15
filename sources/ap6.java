// default package

import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ap6 extends med {
    public final HashMap l;
    public final HashMap m;

    public ap6(bi0 bi0Var) {
        super(new hs6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // bi0
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        return this.k.c(c67Var, y37Var, j);
    }

    @Override // med, bi0
    public final l2c h() {
        return new zo6(((hs6) this.k).o, (byte) 0);
    }

    @Override // med, bi0
    public final boolean j() {
        return false;
    }

    @Override // bi0
    public final void o(f07 f07Var) {
        this.k.o(f07Var);
        c67 c67Var = (c67) this.m.remove(f07Var);
        if (c67Var != null) {
            this.l.remove(c67Var);
        }
    }

    @Override // med
    public final c67 z(c67 c67Var) {
        return c67Var;
    }
}
