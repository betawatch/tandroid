// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class s06 extends bj0 implements Serializable {
    public final transient zp9 e;
    public final transient int f;

    public s06(zp9 zp9Var, int i) {
        this.e = zp9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new x06(this);
    }

    @Override // r3
    public final Collection g() {
        return (m06) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new w06(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        r06 r06Var = (r06) this.e.get(obj);
        if (r06Var != null) {
            return r06Var;
        }
        uv4 uv4Var = r06.b;
        return up9.e;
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
    public v06 a() {
        return this.e;
    }
}
