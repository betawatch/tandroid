// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qlb {
    public final String a;
    public final x06 b;
    public final x06 c;
    public final x06 d;

    public qlb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = x06.b(hashMap);
        this.c = x06.b(hashMap2);
        this.d = x06.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlb)) {
            return false;
        }
        qlb qlbVar = (qlb) obj;
        return Objects.equals(this.a, qlbVar.a) && this.b.equals(qlbVar.b) && this.c.equals(qlbVar.c) && this.d.equals(qlbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
