// default package

import j$.util.Collection;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hq5 extends tp5 implements Collection, java.util.Collection {
    public static final /* synthetic */ int d = 0;
    public transient da9 b;
    public transient jq5 c;

    @Override // tp5
    public final xp5 c() {
        da9 da9Var = this.b;
        if (da9Var != null) {
            return da9Var;
        }
        xp5 c = super.c();
        this.b = (da9) c;
        return c;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hq5)) {
            return false;
        }
        hq5 hq5Var = (hq5) obj;
        ja9 ja9Var = (ja9) this;
        if (ja9Var.size() != hq5Var.size() || p().size() != hq5Var.p().size()) {
            return false;
        }
        for (rt7 rt7Var : hq5Var.p()) {
            if (ja9Var.e.b(rt7Var.a) != rt7Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // tp5
    public final int g(int i, Object[] objArr) {
        ugf it = p().iterator();
        while (it.hasNext()) {
            rt7 rt7Var = (rt7) it.next();
            Arrays.fill(objArr, i, rt7Var.a() + i, rt7Var.a);
            i += rt7Var.a();
        }
        return i;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return pai.c(p());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final ugf iterator() {
        return new eq5(p().iterator());
    }

    public abstract jq5 o();

    public final jq5 p() {
        jq5 jq5Var = this.c;
        if (jq5Var == null) {
            jq5Var = isEmpty() ? ka9.s : new gq5(this, (byte) 0);
            this.c = jq5Var;
        }
        return jq5Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return p().toString();
    }
}
