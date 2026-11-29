// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c5b {
    public final String a;
    public final oq5 b;
    public final oq5 c;
    public final oq5 d;

    public c5b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = oq5.b(hashMap);
        this.c = oq5.b(hashMap2);
        this.d = oq5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5b)) {
            return false;
        }
        c5b c5bVar = (c5b) obj;
        return Objects.equals(this.a, c5bVar.a) && this.b.equals(c5bVar.b) && this.c.equals(c5bVar.c) && this.d.equals(c5bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
