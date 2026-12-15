// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class izc implements xo {
    public final byte a;

    public izc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof izc) || !l6f.a(Integer.valueOf(this.a), Integer.valueOf(((izc) obj).a)) || !l6f.a(1, 1) || !l6f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return l6f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
