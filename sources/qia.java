// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qia {
    public static final qia b = new qia(new HashSet());
    public static final String c;
    public final nv5 a;

    static {
        String str = smc.a;
        c = "0";
    }

    public qia(HashSet hashSet) {
        this.a = nv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qia) {
            return this.a.equals(((qia) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
