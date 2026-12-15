// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kia {
    public static final kia b = new kia(new HashSet());
    public static final String c;
    public final iv5 a;

    static {
        String str = gmc.a;
        c = "0";
    }

    public kia(HashSet hashSet) {
        this.a = iv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kia) {
            return this.a.equals(((kia) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
