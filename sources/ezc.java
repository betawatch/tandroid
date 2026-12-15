// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ezc implements xo {
    public final byte a;

    public ezc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ezc) || !h6f.a(Integer.valueOf(this.a), Integer.valueOf(((ezc) obj).a)) || !h6f.a(1, 1) || !h6f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return h6f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
