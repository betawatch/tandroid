// default package

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class c16 extends ej0 implements Serializable {
    public final transient er9 e;
    public final transient int f;

    public c16(er9 er9Var, int i) {
        this.e = er9Var;
        this.f = i;
    }

    @Override // r3
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // r3
    public final Collection e() {
        return new h16(this);
    }

    @Override // r3
    public final Collection g() {
        return (w06) super.g();
    }

    @Override // r3
    public final Iterator h() {
        return new g16(this);
    }

    @Override // r3
    public final Collection i(Object obj) {
        b16 b16Var = (b16) this.e.get(obj);
        if (b16Var != null) {
            return b16Var;
        }
        bw4 bw4Var = b16.b;
        return zq9.e;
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
    public f16 a() {
        return this.e;
    }
}
