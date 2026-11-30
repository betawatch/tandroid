// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e51 extends aw7 implements Serializable {
    public final bt4 a;
    public final aw7 b;

    public e51(bt4 bt4Var, aw7 aw7Var) {
        this.a = bt4Var;
        this.b = aw7Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        bt4 bt4Var = this.a;
        return this.b.compare(bt4Var.apply(obj), bt4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e51)) {
            return false;
        }
        e51 e51Var = (e51) obj;
        return this.a.equals(e51Var.a) && this.b.equals(e51Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
