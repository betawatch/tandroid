// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ll7 extends r3 {
    public final r3 e;
    public final dj4 f;

    public ll7(r3 r3Var, dj4 dj4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = dj4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new sm6(this.e.a(), new lh6(this, (byte) 17));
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
        return new jw5(this.e.g().iterator(), new pm6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return yve.b((List) this.e.i(obj), new nm6(this.f, obj));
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
