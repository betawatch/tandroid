// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class lq5 extends jh0 implements Serializable {
    public final transient gc9 e;
    public final transient int f;

    public lq5(gc9 gc9Var, int i) {
        this.e = gc9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new qq5(this);
    }

    @Override // r3
    public final Collection g() {
        return (eq5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new pq5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        kq5 kq5Var = (kq5) this.e.get(obj);
        if (kq5Var != null) {
            return kq5Var;
        }
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // r3
    public final Set j() {
        gc9 gc9Var = this.e;
        wq5 wq5Var = gc9Var.b;
        if (wq5Var != null) {
            return wq5Var;
        }
        ec9 d = gc9Var.d();
        gc9Var.b = d;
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
    public oq5 a() {
        return this.e;
    }
}
