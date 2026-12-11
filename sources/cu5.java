// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class cu5 extends sh0 implements Serializable {
    public final transient ih9 e;
    public final transient int f;

    public cu5(ih9 ih9Var, int i) {
        this.e = ih9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new hu5(this);
    }

    @Override // r3
    public final Collection g() {
        return (vt5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new gu5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        bu5 bu5Var = (bu5) this.e.get(obj);
        if (bu5Var != null) {
            return bu5Var;
        }
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // r3
    public final Set j() {
        ih9 ih9Var = this.e;
        nu5 nu5Var = ih9Var.b;
        if (nu5Var != null) {
            return nu5Var;
        }
        gh9 d = ih9Var.d();
        ih9Var.b = d;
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
    public fu5 a() {
        return this.e;
    }
}
