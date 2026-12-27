// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jw7 extends r3 {
    public final r3 e;
    public final yo4 f;

    public jw7(r3 r3Var, yo4 yo4Var) {
        r3Var.getClass();
        this.e = r3Var;
        this.f = yo4Var;
    }

    @Override // r3
    public final void b() {
        this.e.b();
    }

    @Override // r3
    public final Map d() {
        return new xx6(this.e.a(), new as6(this, (byte) 18));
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
        return new f76(this.e.g().iterator(), new ux6(this.f));
    }

    @Override // r3
    public final Collection i(Object obj) {
        return wyg.b((List) this.e.i(obj), new sx6(this.f, obj));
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
