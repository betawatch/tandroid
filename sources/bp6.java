// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bp6 extends b1g {
    public final HashMap l;
    public final HashMap m;

    public bp6(ri0 ri0Var) {
        super(new gs6(ri0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        return this.k.c(a67Var, bl2Var, j);
    }

    @Override // b1g, ri0
    public final cne h() {
        return new ap6(((gs6) this.k).o, (byte) 0);
    }

    @Override // b1g, ri0
    public final boolean j() {
        return false;
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        this.k.o(f07Var);
        a67 a67Var = (a67) this.m.remove(f07Var);
        if (a67Var != null) {
            this.l.remove(a67Var);
        }
    }

    @Override // b1g
    public final a67 z(a67 a67Var) {
        return a67Var;
    }
}
