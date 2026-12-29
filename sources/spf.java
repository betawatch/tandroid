// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class spf implements jp {
    public final byte a;

    public spf(z10 z10Var) {
        this.a = z10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof spf) || !kxh.a(Integer.valueOf(this.a), Integer.valueOf(((spf) obj).a)) || !kxh.a(1, 1) || !kxh.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return kxh.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
