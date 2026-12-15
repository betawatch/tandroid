// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dud implements Serializable {
    public final Object a;

    public dud(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dud) {
            return yff.a(this.a, ((dud) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return go4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
