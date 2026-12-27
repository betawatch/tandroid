// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class epf implements Serializable {
    public final Object a;

    public epf(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof epf) {
            return qbh.a(this.a, ((epf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return cz6.n("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
