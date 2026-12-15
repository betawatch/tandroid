// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class cv5 extends sh0 implements Serializable {
    public final transient qi9 e;
    public final transient int f;

    public cv5(qi9 qi9Var, int i) {
        this.e = qi9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new hv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (vu5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new gv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        bv5 bv5Var = (bv5) this.e.get(obj);
        if (bv5Var != null) {
            return bv5Var;
        }
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // r3
    public final Set j() {
        qi9 qi9Var = this.e;
        nv5 nv5Var = qi9Var.b;
        if (nv5Var != null) {
            return nv5Var;
        }
        oi9 d = qi9Var.d();
        qi9Var.b = d;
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
    public fv5 a() {
        return this.e;
    }
}
