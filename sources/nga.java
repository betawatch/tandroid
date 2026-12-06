// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nga {
    public static final nga b = new nga(new HashSet());
    public static final String c;
    public final kt5 a;

    static {
        String str = dkc.a;
        c = "0";
    }

    public nga(HashSet hashSet) {
        this.a = kt5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nga) {
            return this.a.equals(((nga) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
