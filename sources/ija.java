// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ija {
    public static final ija b = new ija(new HashSet());
    public static final String c;
    public final rv5 a;

    static {
        String str = lbf.a;
        c = "0";
    }

    public ija(HashSet hashSet) {
        this.a = rv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ija) {
            return this.a.equals(((ija) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
