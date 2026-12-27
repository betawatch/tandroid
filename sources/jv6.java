// default package

import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jv6 extends raf {
    public final HashMap l;
    public final HashMap m;

    public jv6(kj0 kj0Var) {
        super(new ez6(kj0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        return this.k.c(xc7Var, t63Var, j);
    }

    @Override // raf, kj0
    public final awd h() {
        return new iv6(((ez6) this.k).o, (byte) 0);
    }

    @Override // raf, kj0
    public final boolean j() {
        return false;
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        this.k.o(c77Var);
        xc7 xc7Var = (xc7) this.m.remove(c77Var);
        if (xc7Var != null) {
            this.l.remove(xc7Var);
        }
    }

    @Override // raf
    public final xc7 z(xc7 xc7Var) {
        return xc7Var;
    }
}
