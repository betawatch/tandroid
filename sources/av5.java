// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class av5 extends sh0 implements Serializable {
    public final transient oi9 e;
    public final transient int f;

    public av5(oi9 oi9Var, int i) {
        this.e = oi9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new fv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (tu5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new ev5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        zu5 zu5Var = (zu5) this.e.get(obj);
        if (zu5Var != null) {
            return zu5Var;
        }
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // r3
    public final Set j() {
        oi9 oi9Var = this.e;
        lv5 lv5Var = oi9Var.b;
        if (lv5Var != null) {
            return lv5Var;
        }
        mi9 d = oi9Var.d();
        oi9Var.b = d;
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
    public dv5 a() {
        return this.e;
    }
}
