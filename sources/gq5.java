// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gq5 {
    public static final gq5 b;
    public final float a;

    static {
        qn4 qn4Var = new qn4();
        qn4Var.a = 0.5f;
        b = new gq5(qn4Var);
    }

    public gq5(qn4 qn4Var) {
        this.a = qn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gq5) {
            return gq5.class.equals(gq5.class) && Float.compare(this.a, ((gq5) obj).a) == 0 && p1f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{gq5.class, Float.valueOf(this.a), null});
    }
}
