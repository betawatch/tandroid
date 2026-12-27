// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qu9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof pu9) {
            return ((pu9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qu9) {
            return g46.a(this.a, ((qu9) obj).a);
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
        if (obj instanceof pu9) {
            return ((pu9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
