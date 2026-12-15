// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pp7 extends r3 {
    public final r3 e;
    public final ul4 f;

    public pp7(r3 r3Var, ul4 ul4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = ul4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new jr6(this.e.a(), new rs6(this, (byte) 14));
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
        return new y06(this.e.g().iterator(), new gr6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return o3f.b((List) this.e.i(obj), new er6(this.f, obj));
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
