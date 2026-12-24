// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mka {
    public static final mka b = new mka(new HashSet());
    public static final String c;
    public final xv5 a;

    static {
        String str = spc.a;
        c = "0";
    }

    public mka(HashSet hashSet) {
        this.a = xv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mka) {
            return this.a.equals(((mka) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
