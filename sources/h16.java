// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class h16 extends s06 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient zp9 b;
    public transient j16 c;

    @Override // s06
    public final x06 c() {
        zp9 zp9Var = this.b;
        if (zp9Var != null) {
            return zp9Var;
        }
        x06 c = super.c();
        this.b = (zp9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h16)) {
            return false;
        }
        h16 h16Var = (h16) obj;
        fq9 fq9Var = (fq9) this;
        if (fq9Var.size() != h16Var.size() || p().size() != h16Var.p().size()) {
            return false;
        }
        for (g68 g68Var : h16Var.p()) {
            if (fq9Var.e.b(g68Var.a) != g68Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // s06
    public final int g(int i, Object[] objArr) {
        wtc it = p().iterator();
        while (it.hasNext()) {
            g68 g68Var = (g68) it.next();
            Arrays.fill(objArr, i, g68Var.a() + i, g68Var.a);
            i += g68Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return amf.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final wtc iterator() {
        return new e16(p().iterator());
    }

    public abstract j16 o();

    public final j16 p() {
        j16 j16Var = this.c;
        if (j16Var == null) {
            j16Var = isEmpty() ? gq9.s : new g16(this, (byte) 0);
            this.c = j16Var;
        }
        return j16Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
