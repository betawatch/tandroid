// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fqd implements Serializable {
    public final Object a;

    public fqd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fqd) {
            return ubf.a(this.a, ((fqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return en4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
