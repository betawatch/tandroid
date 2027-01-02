// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nhg implements lp {
    public static final nhg c;
    public final boolean a;
    public final String b;

    static {
        ubg ubgVar = new ubg((byte) 4, false);
        ubgVar.b = Boolean.FALSE;
        c = new nhg(ubgVar);
    }

    public nhg(ubg ubgVar) {
        this.a = ((Boolean) ubgVar.b).booleanValue();
        this.b = (String) ubgVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nhg)) {
            return false;
        }
        nhg nhgVar = (nhg) obj;
        return y5i.a(null, null) && this.a == nhgVar.a && y5i.a(this.b, nhgVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
