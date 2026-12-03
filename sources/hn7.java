// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hn7 extends r3 {
    public final r3 e;
    public final bo4 f;

    public hn7(r3 r3Var, bo4 bo4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = bo4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new ro6(this.e.a(), new zp6(this, (byte) 14));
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
        return new jy5(this.e.g().iterator(), new oo6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return jze.b((List) this.e.i(obj), new mo6(this.f, obj));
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
