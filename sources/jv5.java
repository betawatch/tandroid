// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class jv5 extends tu5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient ji9 b;
    public transient lv5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jv5)) {
            return false;
        }
        jv5 jv5Var = (jv5) obj;
        pi9 pi9Var = (pi9) this;
        if (pi9Var.size() != jv5Var.size() || o().size() != jv5Var.o().size()) {
            return false;
        }
        for (cz7 cz7Var : jv5Var.o()) {
            if (pi9Var.e.b(cz7Var.a) != cz7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // tu5
    public final zu5 h() {
        ji9 ji9Var = this.b;
        if (ji9Var != null) {
            return ji9Var;
        }
        zu5 h = super.h();
        this.b = (ji9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return baf.c(o());
    }

    @Override // tu5
    public final int i(int i, Object[] objArr) {
        dkc it = o().iterator();
        while (it.hasNext()) {
            cz7 cz7Var = (cz7) it.next();
            Arrays.fill(objArr, i, cz7Var.a() + i, cz7Var.a);
            i += cz7Var.a();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n */
    public final dkc iterator() {
        return new gv5(o().iterator());
    }

    public final lv5 o() {
        lv5 lv5Var = this.c;
        if (lv5Var == null) {
            lv5Var = isEmpty() ? qi9.s : new iv5(this, (byte) 0);
            this.c = lv5Var;
        }
        return lv5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
