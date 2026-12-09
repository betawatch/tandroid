// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iha {
    public static final iha b = new iha(new HashSet());
    public static final String c;
    public final ou5 a;

    static {
        String str = wkc.a;
        c = "0";
    }

    public iha(HashSet hashSet) {
        this.a = ou5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iha) {
            return this.a.equals(((iha) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
