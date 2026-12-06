// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h61 extends r08 implements Serializable {
    public final kv4 a;
    public final r08 b;

    public h61(kv4 kv4Var, r08 r08Var) {
        this.a = kv4Var;
        this.b = r08Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        kv4 kv4Var = this.a;
        return this.b.compare(kv4Var.apply(obj), kv4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h61)) {
            return false;
        }
        h61 h61Var = (h61) obj;
        return this.a.equals(h61Var.a) && this.b.equals(h61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
