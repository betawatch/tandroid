// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
