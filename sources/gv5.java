// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class gv5 extends ii0 implements Serializable {
    public final transient lj9 e;
    public final transient int f;

    public gv5(lj9 lj9Var, int i) {
        this.e = lj9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new lv5(this);
    }

    @Override // r3
    public final Collection g() {
        return (av5) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new kv5(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        fv5 fv5Var = (fv5) this.e.get(obj);
        if (fv5Var != null) {
            return fv5Var;
        }
        yr4 yr4Var = fv5.b;
        return gj9.e;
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
    public jv5 a() {
        return this.e;
    }
}
