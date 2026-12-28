// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jm9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof im9) {
            return ((im9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jm9) {
            return uy5.a(this.a, ((jm9) obj).a);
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
        if (obj instanceof im9) {
            return ((im9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
