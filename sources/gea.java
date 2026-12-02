// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
