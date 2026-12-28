// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ev5 extends ii0 implements Serializable {
    public final transient th9 e;
    public final transient int f;

    public ev5(th9 th9Var, int i) {
        this.e = th9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new jv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (yu5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new iv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        dv5 dv5Var = (dv5) this.e.get(obj);
        if (dv5Var != null) {
            return dv5Var;
        }
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // r3
    public final Set j() {
        return this.e.keySet();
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
    public hv5 a() {
        return this.e;
    }
}
