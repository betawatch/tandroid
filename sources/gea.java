// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gea {
    public static final gea b = new gea(new HashSet());
    public static final String c;
    public final as5 a;

    static {
        String str = mhc.a;
        c = "0";
    }

    public gea(HashSet hashSet) {
        this.a = as5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gea) {
            return this.a.equals(((gea) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
