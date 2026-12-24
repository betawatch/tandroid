// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g81 extends ua8 implements Serializable {
    public final m15 a;
    public final ua8 b;

    public g81(m15 m15Var, ua8 ua8Var) {
        this.a = m15Var;
        this.b = ua8Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        m15 m15Var = this.a;
        return this.b.compare(m15Var.apply(obj), m15Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g81)) {
            return false;
        }
        g81 g81Var = (g81) obj;
        return this.a.equals(g81Var.a) && this.b.equals(g81Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
