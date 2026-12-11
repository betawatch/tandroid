// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class to7 extends r3 {
    public final r3 e;
    public final dd3 f;

    public to7(r3 r3Var, dd3 dd3Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = dd3Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new pq6(this.e.a(), new cp6(this, (byte) 15));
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
        return new c06(this.e.g().iterator(), new mq6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return q1f.b((List) this.e.i(obj), new kq6(this.f, obj));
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
