// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cga {
    public static final cga b = new cga(new HashSet());
    public static final String c;
    public final dt5 a;

    static {
        String str = wjc.a;
        c = "0";
    }

    public cga(HashSet hashSet) {
        this.a = dt5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cga) {
            return this.a.equals(((cga) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
