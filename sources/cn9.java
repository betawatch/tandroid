// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cn9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof an9) {
            return ((an9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cn9) {
            return dy5.a(this.a, ((cn9) obj).a);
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
        if (obj instanceof an9) {
            return ((an9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
