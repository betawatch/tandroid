// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e81 extends x98 implements Serializable {
    public final k15 a;
    public final x98 b;

    public e81(k15 k15Var, x98 x98Var) {
        this.a = k15Var;
        this.b = x98Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        k15 k15Var = this.a;
        return this.b.compare(k15Var.apply(obj), k15Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e81)) {
            return false;
        }
        e81 e81Var = (e81) obj;
        return this.a.equals(e81Var.a) && this.b.equals(e81Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
