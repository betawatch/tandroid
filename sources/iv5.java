// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class iv5 extends su5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient ii9 b;
    public transient kv5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iv5)) {
            return false;
        }
        iv5 iv5Var = (iv5) obj;
        oi9 oi9Var = (oi9) this;
        if (oi9Var.size() != iv5Var.size() || o().size() != iv5Var.o().size()) {
            return false;
        }
        for (bz7 bz7Var : iv5Var.o()) {
            if (oi9Var.e.b(bz7Var.a) != bz7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // su5
    public final yu5 h() {
        ii9 ii9Var = this.b;
        if (ii9Var != null) {
            return ii9Var;
        }
        yu5 h = super.h();
        this.b = (ii9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return z9f.c(o());
    }

    @Override // su5
    public final int i(int i, Object[] objArr) {
        bkc it = o().iterator();
        while (it.hasNext()) {
            bz7 bz7Var = (bz7) it.next();
            Arrays.fill(objArr, i, bz7Var.a() + i, bz7Var.a);
            i += bz7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final bkc iterator() {
        return new fv5(o().iterator());
    }

    public final kv5 o() {
        kv5 kv5Var = this.c;
        if (kv5Var == null) {
            kv5Var = isEmpty() ? pi9.s : new hv5(this, (byte) 0);
            this.c = kv5Var;
        }
        return kv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
