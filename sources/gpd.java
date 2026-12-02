// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
