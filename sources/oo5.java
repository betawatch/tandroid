// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oo5 {
    public static final oo5 b;
    public final float a;

    static {
        yl4 yl4Var = new yl4();
        yl4Var.a = 0.5f;
        b = new oo5(yl4Var);
    }

    public oo5(yl4 yl4Var) {
        this.a = yl4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oo5) {
            return oo5.class.equals(oo5.class) && Float.compare(this.a, ((oo5) obj).a) == 0 && nze.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{oo5.class, Float.valueOf(this.a), null});
    }
}
