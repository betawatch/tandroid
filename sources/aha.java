// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aha {
    public static final aha b = new aha(new HashSet());
    public static final String c;
    public final nu5 a;

    static {
        String str = nkc.a;
        c = "0";
    }

    public aha(HashSet hashSet) {
        this.a = nu5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aha) {
            return this.a.equals(((aha) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
