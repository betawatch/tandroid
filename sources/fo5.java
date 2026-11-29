// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fo5 {
    public static final fo5 b;
    public final float a;

    static {
        bm4 bm4Var = new bm4();
        bm4Var.a = 0.5f;
        b = new fo5(bm4Var);
    }

    public fo5(bm4 bm4Var) {
        this.a = bm4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fo5) {
            return fo5.class.equals(fo5.class) && Float.compare(this.a, ((fo5) obj).a) == 0 && fye.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{fo5.class, Float.valueOf(this.a), null});
    }
}
