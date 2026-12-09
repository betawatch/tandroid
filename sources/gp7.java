// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gp7 extends r3 {
    public final r3 e;
    public final wr3 f;

    public gp7(r3 r3Var, wr3 wr3Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = wr3Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new qq6(this.e.a(), new dp6(this, (byte) 15));
    }

    @Override // r3
    public final Collection e() {
        return new q3(this, (byte) 0);
    }

    @Override // r3
    public final Set f() {
        return this.e.j();
    }

    @Override // r3
    public final Iterator h() {
        return new e06(this.e.g().iterator(), new nq6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return z1f.b((List) this.e.i(obj), new lq6(this.f, obj));
    }

    @Override // r3
    public final boolean k(Object obj, Object obj2) {
        return i(obj).remove(obj2);
    }

    @Override // r3
    public final int l() {
        return this.e.l();
    }
}
