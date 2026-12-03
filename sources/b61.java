// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b61 extends bz7 implements Serializable {
    public final vu4 a;
    public final bz7 b;

    public b61(vu4 vu4Var, bz7 bz7Var) {
        this.a = vu4Var;
        this.b = bz7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        vu4 vu4Var = this.a;
        return this.b.compare(vu4Var.apply(obj), vu4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b61)) {
            return false;
        }
        b61 b61Var = (b61) obj;
        return this.a.equals(b61Var.a) && this.b.equals(b61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
