// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uv9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof tv9) {
            return ((tv9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uv9) {
            return q46.a(this.a, ((uv9) obj).a);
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
        if (obj instanceof tv9) {
            return ((tv9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
