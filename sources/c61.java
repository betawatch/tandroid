// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c61 extends k08 implements Serializable {
    public final fv4 a;
    public final k08 b;

    public c61(fv4 fv4Var, k08 k08Var) {
        this.a = fv4Var;
        this.b = k08Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        fv4 fv4Var = this.a;
        return this.b.compare(fv4Var.apply(obj), fv4Var.apply(obj2));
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
