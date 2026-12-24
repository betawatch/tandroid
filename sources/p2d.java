// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class p2d implements xo {
    public final byte a;

    public p2d(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p2d) || !p9f.a(Integer.valueOf(this.a), Integer.valueOf(((p2d) obj).a)) || !p9f.a(1, 1) || !p9f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return p9f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
