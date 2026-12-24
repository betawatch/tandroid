// default package

import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bp9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof ap9) {
            return ((ap9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bp9) {
            return ry5.a(this.a, ((bp9) obj).a);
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
        if (obj instanceof ap9) {
            return ((ap9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
