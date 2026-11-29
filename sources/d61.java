// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d61 extends jw7 implements Serializable {
    public final gt4 a;
    public final jw7 b;

    public d61(gt4 gt4Var, jw7 jw7Var) {
        this.a = gt4Var;
        this.b = jw7Var;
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
        if (!(obj instanceof d61)) {
            return false;
        }
        d61 d61Var = (d61) obj;
        return this.a.equals(d61Var.a) && this.b.equals(d61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
