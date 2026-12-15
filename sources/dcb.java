// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dcb {
    public final String a;
    public final cv5 b;
    public final cv5 c;
    public final cv5 d;

    public dcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = cv5.b(hashMap);
        this.c = cv5.b(hashMap2);
        this.d = cv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dcb)) {
            return false;
        }
        dcb dcbVar = (dcb) obj;
        return Objects.equals(this.a, dcbVar.a) && this.b.equals(dcbVar.b) && this.c.equals(dcbVar.c) && this.d.equals(dcbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
