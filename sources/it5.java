// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class it5 extends ss5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient ig9 b;
    public transient kt5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof it5)) {
            return false;
        }
        it5 it5Var = (it5) obj;
        og9 og9Var = (og9) this;
        if (og9Var.size() != it5Var.size() || o().size() != it5Var.o().size()) {
            return false;
        }
        for (jx7 jx7Var : it5Var.o()) {
            if (og9Var.e.b(jx7Var.a) != jx7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // ss5
    public final ys5 h() {
        ig9 ig9Var = this.b;
        if (ig9Var != null) {
            return ig9Var;
        }
        ys5 h = super.h();
        this.b = (ig9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return j7f.c(o());
    }

    @Override // ss5
    public final int i(int i, Object[] objArr) {
        rhc it = o().iterator();
        while (it.hasNext()) {
            jx7 jx7Var = (jx7) it.next();
            Arrays.fill(objArr, i, jx7Var.a() + i, jx7Var.a);
            i += jx7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final rhc iterator() {
        return new ft5(o().iterator());
    }

    public final kt5 o() {
        kt5 kt5Var = this.c;
        if (kt5Var == null) {
            kt5Var = isEmpty() ? pg9.s : new ht5(this, (byte) 0);
            this.c = kt5Var;
        }
        return kt5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
