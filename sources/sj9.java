// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sj9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof rj9) {
            return ((rj9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sj9) {
            return pv5.a(this.a, ((sj9) obj).a);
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
        if (obj instanceof rj9) {
            return ((rj9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
