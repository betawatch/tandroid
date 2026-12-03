// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class in7 extends r3 {
    public final r3 e;
    public final co4 f;

    public in7(r3 r3Var, co4 co4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = co4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new so6(this.e.a(), new aq6(this, (byte) 14));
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
        return new ky5(this.e.g().iterator(), new po6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return kze.b((List) this.e.i(obj), new no6(this.f, obj));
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
