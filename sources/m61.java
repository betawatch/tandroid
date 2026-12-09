// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m61 extends w18 implements Serializable {
    public final pv4 a;
    public final w18 b;

    public m61(pv4 pv4Var, w18 w18Var) {
        this.a = pv4Var;
        this.b = w18Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        pv4 pv4Var = this.a;
        return this.b.compare(pv4Var.apply(obj), pv4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m61)) {
            return false;
        }
        m61 m61Var = (m61) obj;
        return this.a.equals(m61Var.a) && this.b.equals(m61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
