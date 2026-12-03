// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uuc implements jo {
    public final byte a;

    public uuc(b10 b10Var) {
        this.a = b10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uuc) || !p1f.a(Integer.valueOf(this.a), Integer.valueOf(((uuc) obj).a)) || !p1f.a(1, 1) || !p1f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return p1f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
