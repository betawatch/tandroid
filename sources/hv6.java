// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hv6 extends c9f {
    public final HashMap l;
    public final HashMap m;

    public hv6(kj0 kj0Var) {
        super(new qy6(kj0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // kj0
    public final o67 c(jc7 jc7Var, s63 s63Var, long j) {
        return this.k.c(jc7Var, s63Var, j);
    }

    @Override // c9f, kj0
    public final nud h() {
        return new gv6(((qy6) this.k).o, (byte) 0);
    }

    @Override // c9f, kj0
    public final boolean j() {
        return false;
    }

    @Override // kj0
    public final void o(o67 o67Var) {
        this.k.o(o67Var);
        jc7 jc7Var = (jc7) this.m.remove(o67Var);
        if (jc7Var != null) {
            this.l.remove(jc7Var);
        }
    }

    @Override // c9f
    public final jc7 z(jc7 jc7Var) {
        return jc7Var;
    }
}
