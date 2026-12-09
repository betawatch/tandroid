// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lxc implements wo {
    public final byte a;

    public lxc(m10 m10Var) {
        this.a = m10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lxc) || !m4f.a(Integer.valueOf(this.a), Integer.valueOf(((lxc) obj).a)) || !m4f.a(1, 1) || !m4f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return m4f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
