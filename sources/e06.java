// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class e06 extends pz5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient hp9 b;
    public transient g06 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e06)) {
            return false;
        }
        e06 e06Var = (e06) obj;
        np9 np9Var = (np9) this;
        if (np9Var.size() != e06Var.size() || p().size() != e06Var.p().size()) {
            return false;
        }
        for (f58 f58Var : e06Var.p()) {
            if (np9Var.e.b(f58Var.a) != f58Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // pz5
    public final uz5 f() {
        hp9 hp9Var = this.b;
        if (hp9Var != null) {
            return hp9Var;
        }
        uz5 f = super.f();
        this.b = (hp9) f;
        return f;
    }

    @Override // pz5
    public final int g(int i, Object[] objArr) {
        xsc it = p().iterator();
        while (it.hasNext()) {
            f58 f58Var = (f58) it.next();
            Arrays.fill(objArr, i, f58Var.a() + i, f58Var.a);
            i += f58Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return vkf.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final xsc iterator() {
        return new b06(p().iterator());
    }

    public abstract g06 o();

    public final g06 p() {
        g06 g06Var = this.c;
        if (g06Var == null) {
            g06Var = isEmpty() ? op9.s : new d06(this, (byte) 0);
            this.c = g06Var;
        }
        return g06Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
