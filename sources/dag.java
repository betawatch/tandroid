// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dag implements jp {
    public static final dag c;
    public final boolean a;
    public final String b;

    static {
        uk9 uk9Var = new uk9((byte) 21, false);
        uk9Var.b = Boolean.FALSE;
        c = new dag(uk9Var);
    }

    public dag(uk9 uk9Var) {
        this.a = ((Boolean) uk9Var.b).booleanValue();
        this.b = (String) uk9Var.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dag)) {
            return false;
        }
        dag dagVar = (dag) obj;
        return kxh.a(null, null) && this.a == dagVar.a && kxh.a(this.b, dagVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
