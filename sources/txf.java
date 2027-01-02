// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class txf implements lp {
    public final byte a;

    public txf(t10 t10Var) {
        this.a = t10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof txf) || !y5i.a(Integer.valueOf(this.a), Integer.valueOf(((txf) obj).a)) || !y5i.a(1, 1) || !y5i.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return y5i.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
