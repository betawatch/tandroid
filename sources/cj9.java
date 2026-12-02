// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cj9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof bj9) {
            return ((bj9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cj9) {
            return uu5.a(this.a, ((cj9) obj).a);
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
        if (obj instanceof bj9) {
            return ((bj9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
