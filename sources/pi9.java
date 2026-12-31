// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pi9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof oi9) {
            return ((oi9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pi9) {
            return lv5.a(this.a, ((pi9) obj).a);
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
        if (obj instanceof oi9) {
            return ((oi9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
