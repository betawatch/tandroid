// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class pr5 extends tg0 implements Serializable {
    public final transient ie9 e;
    public final transient int f;

    public pr5(ie9 ie9Var, int i) {
        this.e = ie9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new ur5(this);
    }

    @Override // r3
    public final Collection g() {
        return (ir5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new tr5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        or5 or5Var = (or5) this.e.get(obj);
        if (or5Var != null) {
            return or5Var;
        }
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // r3
    public final Set j() {
        ie9 ie9Var = this.e;
        as5 as5Var = ie9Var.b;
        if (as5Var != null) {
            return as5Var;
        }
        ge9 d = ie9Var.d();
        ie9Var.b = d;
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
    public sr5 a() {
        return this.e;
    }
}
