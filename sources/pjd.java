// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pjd implements xo {
    public static final pjd c;
    public final boolean a;
    public final String b;

    static {
        qgc qgcVar = new qgc((byte) 10, false);
        qgcVar.b = Boolean.FALSE;
        c = new pjd(qgcVar);
    }

    public pjd(qgc qgcVar) {
        this.a = ((Boolean) qgcVar.b).booleanValue();
        this.b = (String) qgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pjd)) {
            return false;
        }
        pjd pjdVar = (pjd) obj;
        return h6f.a(null, null) && this.a == pjdVar.a && h6f.a(this.b, pjdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
