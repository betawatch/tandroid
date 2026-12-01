// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p51 extends ly7 implements Serializable {
    public final du4 a;
    public final ly7 b;

    public p51(du4 du4Var, ly7 ly7Var) {
        this.a = du4Var;
        this.b = ly7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        du4 du4Var = this.a;
        return this.b.compare(du4Var.apply(obj), du4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p51)) {
            return false;
        }
        p51 p51Var = (p51) obj;
        return this.a.equals(p51Var.a) && this.b.equals(p51Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
