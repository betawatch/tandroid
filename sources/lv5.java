// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class lv5 extends vu5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient li9 b;
    public transient nv5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lv5)) {
            return false;
        }
        lv5 lv5Var = (lv5) obj;
        ri9 ri9Var = (ri9) this;
        if (ri9Var.size() != lv5Var.size() || o().size() != lv5Var.o().size()) {
            return false;
        }
        for (ez7 ez7Var : lv5Var.o()) {
            if (ri9Var.e.b(ez7Var.a) != ez7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // vu5
    public final bv5 h() {
        li9 li9Var = this.b;
        if (li9Var != null) {
            return li9Var;
        }
        bv5 h = super.h();
        this.b = (li9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return daf.c(o());
    }

    @Override // vu5
    public final int i(int i, Object[] objArr) {
        fkc it = o().iterator();
        while (it.hasNext()) {
            ez7 ez7Var = (ez7) it.next();
            Arrays.fill(objArr, i, ez7Var.a() + i, ez7Var.a);
            i += ez7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final fkc iterator() {
        return new iv5(o().iterator());
    }

    public final nv5 o() {
        nv5 nv5Var = this.c;
        if (nv5Var == null) {
            nv5Var = isEmpty() ? si9.s : new kv5(this, (byte) 0);
            this.c = nv5Var;
        }
        return nv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
