// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
