// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class era {
    public static final era b = new era(new HashSet());
    public static final String c;
    public final j16 a;

    static {
        String str = swc.a;
        c = "0";
    }

    public era(HashSet hashSet) {
        this.a = j16.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof era) {
            return this.a.equals(((era) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
