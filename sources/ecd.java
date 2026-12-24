// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ecd implements yp {
    public final byte a;

    public ecd(q20 q20Var) {
        this.a = q20Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ecd) || !tjf.a(Integer.valueOf(this.a), Integer.valueOf(((ecd) obj).a)) || !tjf.a(1, 1) || !tjf.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return tjf.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
