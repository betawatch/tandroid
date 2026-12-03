// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ts5 extends ds5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient te9 b;
    public transient vs5 c;

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ts5)) {
            return false;
        }
        ts5 ts5Var = (ts5) obj;
        ze9 ze9Var = (ze9) this;
        if (ze9Var.size() != ts5Var.size() || o().size() != ts5Var.o().size()) {
            return false;
        }
        for (tv7 tv7Var : ts5Var.o()) {
            if (ze9Var.e.b(tv7Var.a) != tv7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // ds5
    public final js5 h() {
        te9 te9Var = this.b;
        if (te9Var != null) {
            return te9Var;
        }
        js5 h = super.h();
        this.b = (te9) h;
        return h;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return m5f.c(o());
    }

    @Override // ds5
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
        return new qs5(o().iterator());
    }

    public final vs5 o() {
        vs5 vs5Var = this.c;
        if (vs5Var == null) {
            vs5Var = isEmpty() ? af9.s : new ss5(this, (byte) 0);
            this.c = vs5Var;
        }
        return vs5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return o().toString();
    }
}
