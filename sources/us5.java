// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class us5 extends es5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient te9 b;
    public transient ws5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return false;
        }
        us5 us5Var = (us5) obj;
        ze9 ze9Var = (ze9) this;
        if (ze9Var.size() != us5Var.size() || o().size() != us5Var.o().size()) {
            return false;
        }
        for (tv7 tv7Var : us5Var.o()) {
            if (ze9Var.e.b(tv7Var.a) != tv7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // es5
    public final ks5 h() {
        te9 te9Var = this.b;
        if (te9Var != null) {
            return te9Var;
        }
        ks5 h = super.h();
        this.b = (te9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return l5f.c(o());
    }

    @Override // es5
    public final int i(int i, Object[] objArr) {
        vfc it = o().iterator();
        while (it.hasNext()) {
            tv7 tv7Var = (tv7) it.next();
            Arrays.fill(objArr, i, tv7Var.a() + i, tv7Var.a);
            i += tv7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final vfc iterator() {
        return new rs5(o().iterator());
    }

    public final ws5 o() {
        ws5 ws5Var = this.c;
        if (ws5Var == null) {
            ws5Var = isEmpty() ? af9.s : new ts5(this, (byte) 0);
            this.c = ws5Var;
        }
        return ws5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
