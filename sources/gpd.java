// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gpd implements Serializable {
    public final Object a;

    public gpd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gpd) {
            return vaf.a(this.a, ((gpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return rw6.o("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
