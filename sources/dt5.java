// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dt5 {
    public static final dt5 b;
    public final float a;

    static {
        pp4 pp4Var = new pp4();
        pp4Var.a = 0.5f;
        b = new dt5(pp4Var);
    }

    public dt5(pp4 pp4Var) {
        this.a = pp4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dt5) {
            return dt5.class.equals(dt5.class) && Float.compare(this.a, ((dt5) obj).a) == 0 && kxh.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{dt5.class, Float.valueOf(this.a), null});
    }
}
