// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sm7 extends r3 {
    public final r3 e;
    public final th4 f;

    public sm7(r3 r3Var, th4 th4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = th4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new yn6(this.e.a(), new gp6(this, (byte) 14));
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
        return new px5(this.e.g().iterator(), new vn6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return mye.b((List) this.e.i(obj), new tn6(this.f, obj));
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
