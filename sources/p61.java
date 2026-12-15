// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p61 extends n28 implements Serializable {
    public final aw4 a;
    public final n28 b;

    public p61(aw4 aw4Var, n28 n28Var) {
        this.a = aw4Var;
        this.b = n28Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        aw4 aw4Var = this.a;
        return this.b.compare(aw4Var.apply(obj), aw4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p61)) {
            return false;
        }
        p61 p61Var = (p61) obj;
        return this.a.equals(p61Var.a) && this.b.equals(p61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
