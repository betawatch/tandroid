// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class mu5 extends wt5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient mh9 b;
    public transient ou5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mu5)) {
            return false;
        }
        mu5 mu5Var = (mu5) obj;
        sh9 sh9Var = (sh9) this;
        if (sh9Var.size() != mu5Var.size() || o().size() != mu5Var.o().size()) {
            return false;
        }
        for (oy7 oy7Var : mu5Var.o()) {
            if (sh9Var.e.b(oy7Var.a) != oy7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // wt5
    public final cu5 h() {
        mh9 mh9Var = this.b;
        if (mh9Var != null) {
            return mh9Var;
        }
        cu5 h = super.h();
        this.b = (mh9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return e8f.c(o());
    }

    @Override // wt5
    public final int i(int i, Object[] objArr) {
        lic it = o().iterator();
        while (it.hasNext()) {
            oy7 oy7Var = (oy7) it.next();
            Arrays.fill(objArr, i, oy7Var.a() + i, oy7Var.a);
            i += oy7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final lic iterator() {
        return new ju5(o().iterator());
    }

    public final ou5 o() {
        ou5 ou5Var = this.c;
        if (ou5Var == null) {
            ou5Var = isEmpty() ? th9.s : new lu5(this, (byte) 0);
            this.c = ou5Var;
        }
        return ou5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
