// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dn9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof bn9) {
            return ((bn9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dn9) {
            return ey5.a(this.a, ((dn9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof bn9) {
            return ((bn9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
