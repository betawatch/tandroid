// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hp {
    public final int a;
    public final ap b;
    public final xo c;
    public final String d;

    public hp(ap apVar, xo xoVar, String str) {
        this.b = apVar;
        this.c = xoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{apVar, xoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        hp hpVar = (hp) obj;
        return h6f.a(this.b, hpVar.b) && h6f.a(this.c, hpVar.c) && h6f.a(this.d, hpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
