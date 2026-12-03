// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
