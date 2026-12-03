// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class a8b {
    public final String a;
    public final ms5 b;
    public final ms5 c;
    public final ms5 d;

    public a8b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ms5.b(hashMap);
        this.c = ms5.b(hashMap2);
        this.d = ms5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a8b)) {
            return false;
        }
        a8b a8bVar = (a8b) obj;
        return Objects.equals(this.a, a8bVar.a) && this.b.equals(a8bVar.b) && this.c.equals(a8bVar.c) && this.d.equals(a8bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
