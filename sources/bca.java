// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bca {
    public static final bca b = new bca(new HashSet());
    public static final String c;
    public final wq5 a;

    static {
        String str = ifc.a;
        c = "0";
    }

    public bca(HashSet hashSet) {
        this.a = wq5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bca) {
            return this.a.equals(((bca) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
