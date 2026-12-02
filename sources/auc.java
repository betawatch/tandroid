// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class auc implements vn {
    public final byte a;

    public auc(o00 o00Var) {
        this.a = o00Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof auc) || !s0f.a(Integer.valueOf(this.a), Integer.valueOf(((auc) obj).a)) || !s0f.a(1, 1) || !s0f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return s0f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
