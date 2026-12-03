// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uea {
    public static final uea b = new uea(new HashSet());
    public static final String c;
    public final us5 a;

    static {
        String str = gic.a;
        c = "0";
    }

    public uea(HashSet hashSet) {
        this.a = us5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uea) {
            return this.a.equals(((uea) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
