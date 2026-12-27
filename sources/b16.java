// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b16 extends m06 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient up9 b;
    public transient d16 c;

    @Override // m06
    public final r06 c() {
        up9 up9Var = this.b;
        if (up9Var != null) {
            return up9Var;
        }
        r06 c = super.c();
        this.b = (up9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b16)) {
            return false;
        }
        b16 b16Var = (b16) obj;
        aq9 aq9Var = (aq9) this;
        if (aq9Var.size() != b16Var.size() || p().size() != b16Var.p().size()) {
            return false;
        }
        for (b68 b68Var : b16Var.p()) {
            if (aq9Var.e.b(b68Var.a) != b68Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // m06
    public final int g(int i, Object[] objArr) {
        xce it = p().iterator();
        while (it.hasNext()) {
            b68 b68Var = (b68) it.next();
            Arrays.fill(objArr, i, b68Var.a() + i, b68Var.a);
            i += b68Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return g5h.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final xce iterator() {
        return new y06(p().iterator());
    }

    public abstract d16 o();

    public final d16 p() {
        d16 d16Var = this.c;
        if (d16Var == null) {
            d16Var = isEmpty() ? bq9.s : new a16(this, (byte) 0);
            this.c = d16Var;
        }
        return d16Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
