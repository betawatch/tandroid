// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bda {
    public static final bda b = new bda(new HashSet());
    public static final String c;
    public final er5 a;

    static {
        String str = egc.a;
        c = "0";
    }

    public bda(HashSet hashSet) {
        this.a = er5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bda) {
            return this.a.equals(((bda) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
