// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qv7 extends r3 {
    public final r3 e;
    public final br4 f;

    public qv7(r3 r3Var, br4 br4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = br4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new ix6(this.e.a(), new vw6(this, (byte) 15));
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
        return new h66(this.e.g().iterator(), new fx6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return pef.b((List) this.e.i(obj), new dx6(this.f, obj));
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
