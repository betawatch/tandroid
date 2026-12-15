// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rud implements Serializable {
    public final Object a;

    public rud(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rud) {
            return mgf.a(this.a, ((rud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jo4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
