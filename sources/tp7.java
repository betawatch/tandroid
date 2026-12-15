// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tp7 extends r3 {
    public final r3 e;
    public final xl4 f;

    public tp7(r3 r3Var, xl4 xl4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = xl4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new mr6(this.e.a(), new us6(this, (byte) 14));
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
        return new b16(this.e.g().iterator(), new jr6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return a4f.b((List) this.e.i(obj), new hr6(this.f, obj));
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
