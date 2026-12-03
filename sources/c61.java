// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class c61 extends cz7 implements Serializable {
    public final xu4 a;
    public final cz7 b;

    public c61(xu4 xu4Var, cz7 cz7Var) {
        this.a = xu4Var;
        this.b = cz7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        xu4 xu4Var = this.a;
        return this.b.compare(xu4Var.apply(obj), xu4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c61)) {
            return false;
        }
        c61 c61Var = (c61) obj;
        return this.a.equals(c61Var.a) && this.b.equals(c61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
