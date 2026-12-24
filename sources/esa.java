// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class esa {
    public static final esa b = new esa(new HashSet());
    public static final String c;
    public final n16 a;

    static {
        String str = ayc.a;
        c = "0";
    }

    public esa(HashSet hashSet) {
        this.a = n16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof esa) {
            return this.a.equals(((esa) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
