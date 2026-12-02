// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class b8b {
    public final String a;
    public final ns5 b;
    public final ns5 c;
    public final ns5 d;

    public b8b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = ns5.b(hashMap);
        this.c = ns5.b(hashMap2);
        this.d = ns5.b(hashMap3);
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
