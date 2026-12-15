// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class oia {
    public static final oia b = new oia(new HashSet());
    public static final String c;
    public final lv5 a;

    static {
        String str = pmc.a;
        c = "0";
    }

    public oia(HashSet hashSet) {
        this.a = lv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oia) {
            return this.a.equals(((oia) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
