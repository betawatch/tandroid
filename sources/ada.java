// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ada {
    public static final ada b = new ada(new HashSet());
    public static final String c;
    public final hs5 a;

    static {
        String str = pjf.a;
        c = "0";
    }

    public ada(HashSet hashSet) {
        this.a = hs5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ada) {
            return this.a.equals(((ada) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
