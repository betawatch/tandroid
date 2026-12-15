// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gzc implements xo {
    public final byte a;

    public gzc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gzc) || !j6f.a(Integer.valueOf(this.a), Integer.valueOf(((gzc) obj).a)) || !j6f.a(1, 1) || !j6f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return j6f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
