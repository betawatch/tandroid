// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p61 extends v28 implements Serializable {
    public final fw4 a;
    public final v28 b;

    public p61(fw4 fw4Var, v28 v28Var) {
        this.a = fw4Var;
        this.b = v28Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        fw4 fw4Var = this.a;
        return this.b.compare(fw4Var.apply(obj), fw4Var.apply(obj2));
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
