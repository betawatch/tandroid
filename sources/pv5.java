// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pv5 extends av5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient gj9 b;
    public transient rv5 c;

    @Override // av5
    public final fv5 c() {
        gj9 gj9Var = this.b;
        if (gj9Var != null) {
            return gj9Var;
        }
        fv5 c = super.c();
        this.b = (gj9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pv5)) {
            return false;
        }
        pv5 pv5Var = (pv5) obj;
        mj9 mj9Var = (mj9) this;
        if (mj9Var.size() != pv5Var.size() || p().size() != pv5Var.p().size()) {
            return false;
        }
        for (o08 o08Var : pv5Var.p()) {
            if (mj9Var.e.b(o08Var.a) != o08Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // av5
    public final int g(int i, Object[] objArr) {
        s8f it = p().iterator();
        while (it.hasNext()) {
            o08 o08Var = (o08) it.next();
            Arrays.fill(objArr, i, o08Var.a() + i, o08Var.a);
            i += o08Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return b1i.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final s8f iterator() {
        return new mv5(p().iterator());
    }

    public abstract rv5 o();

    public final rv5 p() {
        rv5 rv5Var = this.c;
        if (rv5Var == null) {
            rv5Var = isEmpty() ? nj9.s : new ov5(this, (byte) 0);
            this.c = rv5Var;
        }
        return rv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
