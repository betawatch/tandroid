// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ss5 extends cs5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient se9 b;
    public transient us5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ss5)) {
            return false;
        }
        ss5 ss5Var = (ss5) obj;
        ye9 ye9Var = (ye9) this;
        if (ye9Var.size() != ss5Var.size() || o().size() != ss5Var.o().size()) {
            return false;
        }
        for (sv7 sv7Var : ss5Var.o()) {
            if (ye9Var.e.b(sv7Var.a) != sv7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // cs5
    public final is5 h() {
        se9 se9Var = this.b;
        if (se9Var != null) {
            return se9Var;
        }
        is5 h = super.h();
        this.b = (se9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return l5f.c(o());
    }

    @Override // cs5
    public final int i(int i, Object[] objArr) {
        ufc it = o().iterator();
        while (it.hasNext()) {
            sv7 sv7Var = (sv7) it.next();
            Arrays.fill(objArr, i, sv7Var.a() + i, sv7Var.a);
            i += sv7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final ufc iterator() {
        return new ps5(o().iterator());
    }

    public final us5 o() {
        us5 us5Var = this.c;
        if (us5Var == null) {
            us5Var = isEmpty() ? ze9.s : new rs5(this, (byte) 0);
            this.c = us5Var;
        }
        return us5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
