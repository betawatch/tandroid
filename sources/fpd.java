// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fpd implements Serializable {
    public final Object a;

    public fpd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fpd) {
            return uaf.a(this.a, ((fpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return sw6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
