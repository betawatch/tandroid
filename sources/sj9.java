// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            return qv5.a(this.a, ((sj9) obj).a);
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
