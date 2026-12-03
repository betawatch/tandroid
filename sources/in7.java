// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class in7 extends r3 {
    public final r3 e;
    public final do4 f;

    public in7(r3 r3Var, do4 do4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = do4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new to6(this.e.a(), new bq6(this, (byte) 14));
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
        return new ly5(this.e.g().iterator(), new qo6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return jze.b((List) this.e.i(obj), new oo6(this.f, obj));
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
