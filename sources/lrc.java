// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lrc implements vn {
    public final byte a;

    public lrc(d00 d00Var) {
        this.a = d00Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lrc) || !txe.a(Integer.valueOf(this.a), Integer.valueOf(((lrc) obj).a)) || !txe.a(1, 1) || !txe.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return txe.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
