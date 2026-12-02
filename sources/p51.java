// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class p51 extends my7 implements Serializable {
    public final cu4 a;
    public final my7 b;

    public p51(cu4 cu4Var, my7 my7Var) {
        this.a = cu4Var;
        this.b = my7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cu4 cu4Var = this.a;
        return this.b.compare(cu4Var.apply(obj), cu4Var.apply(obj2));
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
