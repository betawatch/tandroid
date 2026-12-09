// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class du5 extends rh0 implements Serializable {
    public final transient rh9 e;
    public final transient int f;

    public du5(rh9 rh9Var, int i) {
        this.e = rh9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new iu5(this);
    }

    @Override // r3
    public final Collection g() {
        return (wt5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new hu5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        cu5 cu5Var = (cu5) this.e.get(obj);
        if (cu5Var != null) {
            return cu5Var;
        }
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // r3
    public final Set j() {
        rh9 rh9Var = this.e;
        ou5 ou5Var = rh9Var.b;
        if (ou5Var != null) {
            return ou5Var;
        }
        ph9 d = rh9Var.d();
        rh9Var.b = d;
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
    public gu5 a() {
        return this.e;
    }
}
