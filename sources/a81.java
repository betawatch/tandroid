// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a81 extends qa8 implements Serializable {
    public final g15 a;
    public final qa8 b;

    public a81(g15 g15Var, qa8 qa8Var) {
        this.a = g15Var;
        this.b = qa8Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        g15 g15Var = this.a;
        return this.b.compare(g15Var.apply(obj), g15Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a81)) {
            return false;
        }
        a81 a81Var = (a81) obj;
        return this.a.equals(a81Var.a) && this.b.equals(a81Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
