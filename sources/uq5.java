// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class uq5 extends eq5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient bc9 b;
    public transient wq5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uq5)) {
            return false;
        }
        uq5 uq5Var = (uq5) obj;
        hc9 hc9Var = (hc9) this;
        if (hc9Var.size() != uq5Var.size() || o().size() != uq5Var.o().size()) {
            return false;
        }
        for (at7 at7Var : uq5Var.o()) {
            if (hc9Var.e.b(at7Var.a) != at7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // eq5
    public final kq5 h() {
        bc9 bc9Var = this.b;
        if (bc9Var != null) {
            return bc9Var;
        }
        kq5 h = super.h();
        this.b = (bc9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return a2f.c(o());
    }

    @Override // eq5
    public final int i(int i, Object[] objArr) {
        xcc it = o().iterator();
        while (it.hasNext()) {
            at7 at7Var = (at7) it.next();
            Arrays.fill(objArr, i, at7Var.a() + i, at7Var.a);
            i += at7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final xcc iterator() {
        return new rq5(o().iterator());
    }

    public final wq5 o() {
        wq5 wq5Var = this.c;
        if (wq5Var == null) {
            wq5Var = isEmpty() ? ic9.s : new tq5(this, (byte) 0);
            this.c = wq5Var;
        }
        return wq5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
