// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
