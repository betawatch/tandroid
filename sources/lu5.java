// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class lu5 extends vt5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient dh9 b;
    public transient nu5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lu5)) {
            return false;
        }
        lu5 lu5Var = (lu5) obj;
        jh9 jh9Var = (jh9) this;
        if (jh9Var.size() != lu5Var.size() || o().size() != lu5Var.o().size()) {
            return false;
        }
        for (by7 by7Var : lu5Var.o()) {
            if (jh9Var.e.b(by7Var.a) != by7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // vt5
    public final bu5 h() {
        dh9 dh9Var = this.b;
        if (dh9Var != null) {
            return dh9Var;
        }
        bu5 h = super.h();
        this.b = (dh9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return v7f.c(o());
    }

    @Override // vt5
    public final int i(int i, Object[] objArr) {
        bic it = o().iterator();
        while (it.hasNext()) {
            by7 by7Var = (by7) it.next();
            Arrays.fill(objArr, i, by7Var.a() + i, by7Var.a);
            i += by7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final bic iterator() {
        return new iu5(o().iterator());
    }

    public final nu5 o() {
        nu5 nu5Var = this.c;
        if (nu5Var == null) {
            nu5Var = isEmpty() ? kh9.s : new ku5(this, (byte) 0);
            this.c = nu5Var;
        }
        return nu5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
