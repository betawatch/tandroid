// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class qr5 extends tg0 implements Serializable {
    public final transient he9 e;
    public final transient int f;

    public qr5(he9 he9Var, int i) {
        this.e = he9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new vr5(this);
    }

    @Override // r3
    public final Collection g() {
        return (jr5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new ur5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        pr5 pr5Var = (pr5) this.e.get(obj);
        if (pr5Var != null) {
            return pr5Var;
        }
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // r3
    public final Set j() {
        he9 he9Var = this.e;
        bs5 bs5Var = he9Var.b;
        if (bs5Var != null) {
            return bs5Var;
        }
        fe9 d = he9Var.d();
        he9Var.b = d;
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
    public tr5 a() {
        return this.e;
    }
}
