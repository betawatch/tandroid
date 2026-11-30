// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e51 extends hx7 implements Serializable {
    public final gt4 a;
    public final hx7 b;

    public e51(gt4 gt4Var, hx7 hx7Var) {
        this.a = gt4Var;
        this.b = hx7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        gt4 gt4Var = this.a;
        return this.b.compare(gt4Var.apply(obj), gt4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e51)) {
            return false;
        }
        e51 e51Var = (e51) obj;
        return this.a.equals(e51Var.a) && this.b.equals(e51Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
