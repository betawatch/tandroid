// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fn9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof dn9) {
            return ((dn9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fn9) {
            return gy5.a(this.a, ((fn9) obj).a);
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
        if (obj instanceof dn9) {
            return ((dn9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
