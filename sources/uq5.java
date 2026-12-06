// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uq5 {
    public static final uq5 b;
    public final float a;

    static {
        ao4 ao4Var = new ao4();
        ao4Var.a = 0.5f;
        b = new uq5(ao4Var);
    }

    public uq5(ao4 ao4Var) {
        this.a = ao4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uq5) {
            return uq5.class.equals(uq5.class) && Float.compare(this.a, ((uq5) obj).a) == 0 && o3f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{uq5.class, Float.valueOf(this.a), null});
    }
}
