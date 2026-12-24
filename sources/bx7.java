// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bx7 extends r3 {
    public final r3 e;
    public final up4 f;

    public bx7(r3 r3Var, up4 up4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = up4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new sy6(this.e.a(), new xs6(this, (byte) 18));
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
        return new p76(this.e.g().iterator(), new py6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return chf.b((List) this.e.i(obj), new ny6(this.f, obj));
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
