// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class js5 extends gh0 implements Serializable {
    public final transient xe9 e;
    public final transient int f;

    public js5(xe9 xe9Var, int i) {
        this.e = xe9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new os5(this);
    }

    @Override // r3
    public final Collection g() {
        return (cs5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new ns5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        is5 is5Var = (is5) this.e.get(obj);
        if (is5Var != null) {
            return is5Var;
        }
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // r3
    public final Set j() {
        xe9 xe9Var = this.e;
        us5 us5Var = xe9Var.b;
        if (us5Var != null) {
            return us5Var;
        }
        ve9 d = xe9Var.d();
        xe9Var.b = d;
        return d;
    }

    @Override // r3
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // r3
    public final int l() {
        return this.f;
    }

    @Override // r3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public ms5 a() {
        return this.e;
    }
}
