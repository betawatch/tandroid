// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jmd implements Serializable {
    public final Object a;

    public jmd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jmd) {
            return w7f.a(this.a, ((jmd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return me4.y("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
