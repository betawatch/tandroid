// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class d6e implements Serializable {
    public final Object a;

    public d6e(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d6e) {
            return lsf.a(this.a, ((d6e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return jz6.n("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
