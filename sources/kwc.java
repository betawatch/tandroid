// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kwc implements ko {
    public final byte a;

    public kwc(c10 c10Var) {
        this.a = c10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kwc) || !k3f.a(Integer.valueOf(this.a), Integer.valueOf(((kwc) obj).a)) || !k3f.a(1, 1) || !k3f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return k3f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
