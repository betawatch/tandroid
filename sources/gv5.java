// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class gv5 extends qu5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient fi9 b;
    public transient iv5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gv5)) {
            return false;
        }
        gv5 gv5Var = (gv5) obj;
        li9 li9Var = (li9) this;
        if (li9Var.size() != gv5Var.size() || o().size() != gv5Var.o().size()) {
            return false;
        }
        for (yy7 yy7Var : gv5Var.o()) {
            if (li9Var.e.b(yy7Var.a) != yy7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // qu5
    public final wu5 h() {
        fi9 fi9Var = this.b;
        if (fi9Var != null) {
            return fi9Var;
        }
        wu5 h = super.h();
        this.b = (fi9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return p9f.c(o());
    }

    @Override // qu5
    public final int i(int i, Object[] objArr) {
        ujc it = o().iterator();
        while (it.hasNext()) {
            yy7 yy7Var = (yy7) it.next();
            Arrays.fill(objArr, i, yy7Var.a() + i, yy7Var.a);
            i += yy7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final ujc iterator() {
        return new dv5(o().iterator());
    }

    public final iv5 o() {
        iv5 iv5Var = this.c;
        if (iv5Var == null) {
            iv5Var = isEmpty() ? mi9.s : new fv5(this, (byte) 0);
            this.c = iv5Var;
        }
        return iv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
