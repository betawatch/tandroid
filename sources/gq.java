// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gq {
    public final int a;
    public final zp b;
    public final wp c;
    public final String d;

    public gq(zp zpVar, wp wpVar, String str) {
        this.b = zpVar;
        this.c = wpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{zpVar, wpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gq)) {
            return false;
        }
        gq gqVar = (gq) obj;
        return a3h.a(this.b, gqVar.b) && a3h.a(this.c, gqVar.c) && a3h.a(this.d, gqVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
