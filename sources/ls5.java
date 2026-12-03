// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class ls5 extends hh0 implements Serializable {
    public final transient ye9 e;
    public final transient int f;

    public ls5(ye9 ye9Var, int i) {
        this.e = ye9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new qs5(this);
    }

    @Override // r3
    public final Collection g() {
        return (es5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new ps5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        ks5 ks5Var = (ks5) this.e.get(obj);
        if (ks5Var != null) {
            return ks5Var;
        }
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // r3
    public final Set j() {
        ye9 ye9Var = this.e;
        ws5 ws5Var = ye9Var.b;
        if (ws5Var != null) {
            return ws5Var;
        }
        we9 d = ye9Var.d();
        ye9Var.b = d;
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
    public os5 a() {
        return this.e;
    }
}
