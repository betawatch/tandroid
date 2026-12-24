// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ayd implements Serializable {
    public final Object a;

    public ayd(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ayd) {
            return rjf.a(this.a, ((ayd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ho4.x("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
