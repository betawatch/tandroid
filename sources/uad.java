// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uad implements yp {
    public final byte a;

    public uad(q20 q20Var) {
        this.a = q20Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uad) || !lif.a(Integer.valueOf(this.a), Integer.valueOf(((uad) obj).a)) || !lif.a(1, 1) || !lif.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return lif.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
