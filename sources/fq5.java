// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fq5 {
    public static final fq5 b;
    public final float a;

    static {
        pn4 pn4Var = new pn4();
        pn4Var.a = 0.5f;
        b = new fq5(pn4Var);
    }

    public fq5(pn4 pn4Var) {
        this.a = pn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fq5) {
            return fq5.class.equals(fq5.class) && Float.compare(this.a, ((fq5) obj).a) == 0 && q1f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{fq5.class, Float.valueOf(this.a), null});
    }
}
