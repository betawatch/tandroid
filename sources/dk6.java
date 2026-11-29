// default package

import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dk6 extends s6d {
    public final HashMap l;
    public final HashMap m;

    public dk6(sh0 sh0Var) {
        super(new ln6(sh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // sh0
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        return this.k.c(s17Var, oz6Var, j);
    }

    @Override // s6d, sh0
    public final cvb h() {
        return new ck6(((ln6) this.k).o, (byte) 0);
    }

    @Override // s6d, sh0
    public final boolean j() {
        return false;
    }

    @Override // sh0
    public final void o(vv6 vv6Var) {
        this.k.o(vv6Var);
        s17 s17Var = (s17) this.m.remove(vv6Var);
        if (s17Var != null) {
            this.l.remove(s17Var);
        }
    }

    @Override // s6d
    public final s17 z(s17 s17Var) {
        return s17Var;
    }
}
