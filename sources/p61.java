// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p61 extends s28 implements Serializable {
    public final dw4 a;
    public final s28 b;

    public p61(dw4 dw4Var, s28 s28Var) {
        this.a = dw4Var;
        this.b = s28Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        dw4 dw4Var = this.a;
        return this.b.compare(dw4Var.apply(obj), dw4Var.apply(obj2));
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
