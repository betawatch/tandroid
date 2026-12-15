// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ecb {
    public final String a;
    public final dv5 b;
    public final dv5 c;
    public final dv5 d;

    public ecb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = dv5.b(hashMap);
        this.c = dv5.b(hashMap2);
        this.d = dv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ecb)) {
            return false;
        }
        ecb ecbVar = (ecb) obj;
        return Objects.equals(this.a, ecbVar.a) && this.b.equals(ecbVar.b) && this.c.equals(ecbVar.c) && this.d.equals(ecbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
