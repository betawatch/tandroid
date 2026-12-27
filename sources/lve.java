// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lve implements wp {
    public final byte a;

    public lve(o20 o20Var) {
        this.a = o20Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lve) || !a3h.a(Integer.valueOf(this.a), Integer.valueOf(((lve) obj).a)) || !a3h.a(1, 1) || !a3h.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return a3h.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
