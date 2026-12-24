// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class l16 extends w06 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient zq9 b;
    public transient n16 c;

    @Override // w06
    public final b16 c() {
        zq9 zq9Var = this.b;
        if (zq9Var != null) {
            return zq9Var;
        }
        b16 c = super.c();
        this.b = (zq9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l16)) {
            return false;
        }
        l16 l16Var = (l16) obj;
        fr9 fr9Var = (fr9) this;
        if (fr9Var.size() != l16Var.size() || p().size() != l16Var.p().size()) {
            return false;
        }
        for (u68 u68Var : l16Var.p()) {
            if (fr9Var.e.b(u68Var.a) != u68Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // w06
    public final int g(int i, Object[] objArr) {
        fvc it = p().iterator();
        while (it.hasNext()) {
            u68 u68Var = (u68) it.next();
            Arrays.fill(objArr, i, u68Var.a() + i, u68Var.a);
            i += u68Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return inf.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final fvc iterator() {
        return new i16(p().iterator());
    }

    public abstract n16 o();

    public final n16 p() {
        n16 n16Var = this.c;
        if (n16Var == null) {
            n16Var = isEmpty() ? gr9.s : new k16(this, (byte) 0);
            this.c = n16Var;
        }
        return n16Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
