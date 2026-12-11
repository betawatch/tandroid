// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class msd implements Serializable {
    public final Object a;

    public msd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof msd) {
            return eef.a(this.a, ((msd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ah4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
