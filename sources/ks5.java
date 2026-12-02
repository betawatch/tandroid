// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class ks5 extends gh0 implements Serializable {
    public final transient ye9 e;
    public final transient int f;

    public ks5(ye9 ye9Var, int i) {
        this.e = ye9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new ps5(this);
    }

    @Override // r3
    public final Collection g() {
        return (ds5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new os5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        js5 js5Var = (js5) this.e.get(obj);
        if (js5Var != null) {
            return js5Var;
        }
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // r3
    public final Set j() {
        ye9 ye9Var = this.e;
        vs5 vs5Var = ye9Var.b;
        if (vs5Var != null) {
            return vs5Var;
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
    public ns5 a() {
        return this.e;
    }
}
