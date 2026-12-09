// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dm9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof cm9) {
            return ((cm9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dm9) {
            return hx5.a(this.a, ((dm9) obj).a);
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
        if (obj instanceof cm9) {
            return ((cm9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
