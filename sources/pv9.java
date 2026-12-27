// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pv9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof ov9) {
            return ((ov9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pv9) {
            return i46.a(this.a, ((pv9) obj).a);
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
        if (obj instanceof ov9) {
            return ((ov9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
