// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class nv5 extends yu5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient oh9 b;
    public transient pv5 c;

    @Override // yu5
    public final dv5 c() {
        oh9 oh9Var = this.b;
        if (oh9Var != null) {
            return oh9Var;
        }
        dv5 c = super.c();
        this.b = (oh9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nv5)) {
            return false;
        }
        nv5 nv5Var = (nv5) obj;
        uh9 uh9Var = (uh9) this;
        if (uh9Var.size() != nv5Var.size() || p().size() != nv5Var.p().size()) {
            return false;
        }
        for (iz7 iz7Var : nv5Var.p()) {
            if (uh9Var.e.b(iz7Var.a) != iz7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // yu5
    public final int g(int i, Object[] objArr) {
        b5f it = p().iterator();
        while (it.hasNext()) {
            iz7 iz7Var = (iz7) it.next();
            Arrays.fill(objArr, i, iz7Var.a() + i, iz7Var.a);
            i += iz7Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return jxh.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final b5f iterator() {
        return new kv5(p().iterator());
    }

    public abstract pv5 o();

    public final pv5 p() {
        pv5 pv5Var = this.c;
        if (pv5Var == null) {
            pv5Var = isEmpty() ? vh9.s : new mv5(this, (byte) 0);
            this.c = pv5Var;
        }
        return pv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
