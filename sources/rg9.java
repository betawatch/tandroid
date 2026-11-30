// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rg9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof qg9) {
            return ((qg9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rg9) {
            return us5.a(this.a, ((rg9) obj).a);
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
        if (obj instanceof qg9) {
            return ((qg9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
