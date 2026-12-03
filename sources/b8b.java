// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class b8b {
    public final String a;
    public final os5 b;
    public final os5 c;
    public final os5 d;

    public b8b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = os5.b(hashMap);
        this.c = os5.b(hashMap2);
        this.d = os5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8b)) {
            return false;
        }
        b8b b8bVar = (b8b) obj;
        return Objects.equals(this.a, b8bVar.a) && this.b.equals(b8bVar.b) && this.c.equals(b8bVar.c) && this.d.equals(b8bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
