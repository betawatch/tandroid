// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class mv5 extends sh0 implements Serializable {
    public final transient lk9 e;
    public final transient int f;

    public mv5(lk9 lk9Var, int i) {
        this.e = lk9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new rv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (fv5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new qv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        lv5 lv5Var = (lv5) this.e.get(obj);
        if (lv5Var != null) {
            return lv5Var;
        }
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // r3
    public final Set j() {
        lk9 lk9Var = this.e;
        xv5 xv5Var = lk9Var.b;
        if (xv5Var != null) {
            return xv5Var;
        }
        jk9 d = lk9Var.d();
        lk9Var.b = d;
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
    public pv5 a() {
        return this.e;
    }
}
