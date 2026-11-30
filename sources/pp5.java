// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class pp5 extends ig0 implements Serializable {
    public final transient wb9 e;
    public final transient int f;

    public pp5(wb9 wb9Var, int i) {
        this.e = wb9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new up5(this);
    }

    @Override // r3
    public final Collection g() {
        return (ip5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new tp5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        op5 op5Var = (op5) this.e.get(obj);
        if (op5Var != null) {
            return op5Var;
        }
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // r3
    public final Set j() {
        wb9 wb9Var = this.e;
        aq5 aq5Var = wb9Var.b;
        if (aq5Var != null) {
            return aq5Var;
        }
        ub9 d = wb9Var.d();
        wb9Var.b = d;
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
    public sp5 a() {
        return this.e;
    }
}
