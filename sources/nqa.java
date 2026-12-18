// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nqa {
    public static final nqa b = new nqa(new HashSet());
    public static final String c;
    public final g06 a;

    static {
        String str = ovc.a;
        c = "0";
    }

    public nqa(HashSet hashSet) {
        this.a = g06.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nqa) {
            return this.a.equals(((nqa) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
