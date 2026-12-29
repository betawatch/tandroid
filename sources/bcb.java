// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bcb {
    public final String a;
    public final jv5 b;
    public final jv5 c;
    public final jv5 d;

    public bcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = jv5.b(hashMap);
        this.c = jv5.b(hashMap2);
        this.d = jv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bcb)) {
            return false;
        }
        bcb bcbVar = (bcb) obj;
        return Objects.equals(this.a, bcbVar.a) && this.b.equals(bcbVar.b) && this.c.equals(bcbVar.c) && this.d.equals(bcbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
