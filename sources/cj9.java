// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
