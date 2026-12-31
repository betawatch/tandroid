// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fs5 extends rr5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient wd9 b;
    public transient hs5 c;

    @Override // rr5
    public final vr5 c() {
        wd9 wd9Var = this.b;
        if (wd9Var != null) {
            return wd9Var;
        }
        vr5 c = super.c();
        this.b = (wd9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fs5)) {
            return false;
        }
        fs5 fs5Var = (fs5) obj;
        ce9 ce9Var = (ce9) this;
        if (ce9Var.size() != fs5Var.size() || p().size() != fs5Var.p().size()) {
            return false;
        }
        for (hw7 hw7Var : fs5Var.p()) {
            if (ce9Var.e.b(hw7Var.a) != hw7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // rr5
    public final int g(int i, Object[] objArr) {
        vgf it = p().iterator();
        while (it.hasNext()) {
            hw7 hw7Var = (hw7) it.next();
            Arrays.fill(objArr, i, hw7Var.a() + i, hw7Var.a);
            i += hw7Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return d9i.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final vgf iterator() {
        return new cs5(p().iterator());
    }

    public abstract hs5 o();

    public final hs5 p() {
        hs5 hs5Var = this.c;
        if (hs5Var == null) {
            hs5Var = isEmpty() ? de9.s : new es5(this, (byte) 0);
            this.c = hs5Var;
        }
        return hs5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
