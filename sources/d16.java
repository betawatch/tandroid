// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class d16 extends o06 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient tq9 b;
    public transient f16 c;

    @Override // o06
    public final t06 c() {
        tq9 tq9Var = this.b;
        if (tq9Var != null) {
            return tq9Var;
        }
        t06 c = super.c();
        this.b = (tq9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d16)) {
            return false;
        }
        d16 d16Var = (d16) obj;
        zq9 zq9Var = (zq9) this;
        if (zq9Var.size() != d16Var.size() || p().size() != d16Var.p().size()) {
            return false;
        }
        for (p68 p68Var : d16Var.p()) {
            if (zq9Var.e.b(p68Var.a) != p68Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // o06
    public final int g(int i, Object[] objArr) {
        jee it = p().iterator();
        while (it.hasNext()) {
            p68 p68Var = (p68) it.next();
            Arrays.fill(objArr, i, p68Var.a() + i, p68Var.a);
            i += p68Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return u6h.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final jee iterator() {
        return new a16(p().iterator());
    }

    public abstract f16 o();

    public final f16 p() {
        f16 f16Var = this.c;
        if (f16Var == null) {
            f16Var = isEmpty() ? ar9.s : new c16(this, (byte) 0);
            this.c = f16Var;
        }
        return f16Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
