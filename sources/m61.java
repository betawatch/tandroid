// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class m61 extends l18 implements Serializable {
    public final nv4 a;
    public final l18 b;

    public m61(nv4 nv4Var, l18 l18Var) {
        this.a = nv4Var;
        this.b = l18Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        nv4 nv4Var = this.a;
        return this.b.compare(nv4Var.apply(obj), nv4Var.apply(obj2));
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
