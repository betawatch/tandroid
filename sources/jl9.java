// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jl9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof il9) {
            return ((il9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jl9) {
            return dw5.a(this.a, ((jl9) obj).a);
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
        if (obj instanceof il9) {
            return ((il9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
