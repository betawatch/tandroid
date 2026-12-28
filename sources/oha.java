// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oha {
    public static final oha b = new oha(new HashSet());
    public static final String c;
    public final pv5 a;

    static {
        String str = t7f.a;
        c = "0";
    }

    public oha(HashSet hashSet) {
        this.a = pv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof oha) {
            return this.a.equals(((oha) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
