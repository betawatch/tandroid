// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b5b {
    public final String a;
    public final zr5 b;
    public final zr5 c;
    public final zr5 d;

    public b5b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = zr5.b(hashMap);
        this.c = zr5.b(hashMap2);
        this.d = zr5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5b)) {
            return false;
        }
        b5b b5bVar = (b5b) obj;
        return Objects.equals(this.a, b5bVar.a) && this.b.equals(b5bVar.b) && this.c.equals(b5bVar.c) && this.d.equals(b5bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
