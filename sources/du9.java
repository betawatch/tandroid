// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class du9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof cu9) {
            return ((cu9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof du9) {
            return j36.a(this.a, ((du9) obj).a);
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
        if (obj instanceof cu9) {
            return ((cu9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
