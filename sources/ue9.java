// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ue9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof te9) {
            return ((te9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ue9) {
            return mt5.a(this.a, ((ue9) obj).a);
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
        if (obj instanceof te9) {
            return ((te9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
