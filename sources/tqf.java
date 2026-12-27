// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tqf implements Serializable {
    public final Object a;

    public tqf(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tqf) {
            return ddh.a(this.a, ((tqf) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return qz6.n("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
