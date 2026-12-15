// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p61 extends r28 implements Serializable {
    public final cw4 a;
    public final r28 b;

    public p61(cw4 cw4Var, r28 r28Var) {
        this.a = cw4Var;
        this.b = r28Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cw4 cw4Var = this.a;
        return this.b.compare(cw4Var.apply(obj), cw4Var.apply(obj2));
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
