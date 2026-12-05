// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ss5 extends hh0 implements Serializable {
    public final transient dg9 e;
    public final transient int f;

    public ss5(dg9 dg9Var, int i) {
        this.e = dg9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new xs5(this);
    }

    @Override // r3
    public final Collection g() {
        return (ls5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new ws5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        rs5 rs5Var = (rs5) this.e.get(obj);
        if (rs5Var != null) {
            return rs5Var;
        }
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // r3
    public final Set j() {
        dg9 dg9Var = this.e;
        dt5 dt5Var = dg9Var.b;
        if (dt5Var != null) {
            return dt5Var;
        }
        bg9 d = dg9Var.d();
        dg9Var.b = d;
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
    public vs5 a() {
        return this.e;
    }
}
