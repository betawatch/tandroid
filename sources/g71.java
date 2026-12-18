// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g71 extends f98 implements Serializable {
    public final h05 a;
    public final f98 b;

    public g71(h05 h05Var, f98 f98Var) {
        this.a = h05Var;
        this.b = f98Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        h05 h05Var = this.a;
        return this.b.compare(h05Var.apply(obj), h05Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g71)) {
            return false;
        }
        g71 g71Var = (g71) obj;
        return this.a.equals(g71Var.a) && this.b.equals(g71Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
