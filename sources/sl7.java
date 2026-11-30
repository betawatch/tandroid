// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sl7 extends r3 {
    public final r3 e;
    public final bj4 f;

    public sl7(r3 r3Var, bj4 bj4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = bj4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new bn6(this.e.a(), new fp6(this, (byte) 13));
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
        return new rw5(this.e.g().iterator(), new ym6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return gxe.b((List) this.e.i(obj), new wm6(this.f, obj));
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
