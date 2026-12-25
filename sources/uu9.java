// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uu9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof tu9) {
            return ((tu9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uu9) {
            return n46.a(this.a, ((uu9) obj).a);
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
        if (obj instanceof tu9) {
            return ((tu9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
