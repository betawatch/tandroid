// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        return m1h.a(this.b, gqVar.b) && m1h.a(this.c, gqVar.c) && m1h.a(this.d, gqVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
