// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class co9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof bo9) {
            return ((bo9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof co9) {
            return vy5.a(this.a, ((co9) obj).a);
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
        if (obj instanceof bo9) {
            return ((bo9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
