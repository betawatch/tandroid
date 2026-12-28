// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ahg implements Serializable {
    public final Object a;

    public ahg(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ahg) {
            return w3i.a(this.a, ((ahg) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ss6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
