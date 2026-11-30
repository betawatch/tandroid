// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qk7 extends r3 {
    public final r3 e;
    public final hk4 f;

    public qk7(r3 r3Var, hk4 hk4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = hk4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new xl6(this.e.a(), new gn6(this, (byte) 14));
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
        return new ov5(this.e.g().iterator(), new ul6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return lve.b((List) this.e.i(obj), new sl6(this.f, obj));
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
