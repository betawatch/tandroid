// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rkb {
    public final String a;
    public final v06 b;
    public final v06 c;
    public final v06 d;

    public rkb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = v06.b(hashMap);
        this.c = v06.b(hashMap2);
        this.d = v06.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkb)) {
            return false;
        }
        rkb rkbVar = (rkb) obj;
        return Objects.equals(this.a, rkbVar.a) && this.b.equals(rkbVar.b) && this.c.equals(rkbVar.c) && this.d.equals(rkbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
