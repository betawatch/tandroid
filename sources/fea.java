// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fea {
    public static final fea b = new fea(new HashSet());
    public static final String c;
    public final bs5 a;

    static {
        String str = jhc.a;
        c = "0";
    }

    public fea(HashSet hashSet) {
        this.a = bs5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fea) {
            return this.a.equals(((fea) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
