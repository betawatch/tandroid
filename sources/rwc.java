// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rwc implements po {
    public final byte a;

    public rwc(h10 h10Var) {
        this.a = h10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rwc) || !o3f.a(Integer.valueOf(this.a), Integer.valueOf(((rwc) obj).a)) || !o3f.a(1, 1) || !o3f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return o3f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
