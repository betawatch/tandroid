// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cxc implements wo {
    public final byte a;

    public cxc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cxc) || !d4f.a(Integer.valueOf(this.a), Integer.valueOf(((cxc) obj).a)) || !d4f.a(1, 1) || !d4f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return d4f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
