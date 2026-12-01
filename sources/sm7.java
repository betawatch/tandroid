// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sm7 extends r3 {
    public final r3 e;
    public final uh4 f;

    public sm7(r3 r3Var, uh4 uh4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = uh4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new zn6(this.e.a(), new hp6(this, (byte) 14));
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
        return new qx5(this.e.g().iterator(), new wn6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return lye.b((List) this.e.i(obj), new un6(this.f, obj));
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
