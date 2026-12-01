// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class hed implements vn {
    public static final hed c;
    public final boolean a;
    public final String b;

    static {
        qob qobVar = new qob((byte) 9, false);
        qobVar.b = Boolean.FALSE;
        c = new hed(qobVar);
    }

    public hed(qob qobVar) {
        this.a = ((Boolean) qobVar.b).booleanValue();
        this.b = (String) qobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hed)) {
            return false;
        }
        hed hedVar = (hed) obj;
        return s0f.a(null, null) && this.a == hedVar.a && s0f.a(this.b, hedVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
