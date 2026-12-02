// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
