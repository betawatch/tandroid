// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gqd implements Serializable {
    public final Object a;

    public gqd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gqd) {
            return vbf.a(this.a, ((gqd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jg4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
