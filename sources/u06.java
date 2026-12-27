// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class u06 extends bj0 implements Serializable {
    public final transient yq9 e;
    public final transient int f;

    public u06(yq9 yq9Var, int i) {
        this.e = yq9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new z06(this);
    }

    @Override // r3
    public final Collection g() {
        return (o06) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new y06(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        t06 t06Var = (t06) this.e.get(obj);
        if (t06Var != null) {
            return t06Var;
        }
        vv4 vv4Var = t06.b;
        return tq9.e;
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
    public x06 a() {
        return this.e;
    }
}
