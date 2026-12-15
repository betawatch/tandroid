// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gcb {
    public final String a;
    public final fv5 b;
    public final fv5 c;
    public final fv5 d;

    public gcb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = fv5.b(hashMap);
        this.c = fv5.b(hashMap2);
        this.d = fv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcb)) {
            return false;
        }
        gcb gcbVar = (gcb) obj;
        return Objects.equals(this.a, gcbVar.a) && this.b.equals(gcbVar.b) && this.c.equals(gcbVar.c) && this.d.equals(gcbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
