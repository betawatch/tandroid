// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nia {
    public static final nia b = new nia(new HashSet());
    public static final String c;
    public final kv5 a;

    static {
        String str = nmc.a;
        c = "0";
    }

    public nia(HashSet hashSet) {
        this.a = kv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nia) {
            return this.a.equals(((nia) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
