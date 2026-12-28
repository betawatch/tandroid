// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iab {
    public final String a;
    public final hv5 b;
    public final hv5 c;
    public final hv5 d;

    public iab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = hv5.b(hashMap);
        this.c = hv5.b(hashMap2);
        this.d = hv5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iab)) {
            return false;
        }
        iab iabVar = (iab) obj;
        return Objects.equals(this.a, iabVar.a) && this.b.equals(iabVar.b) && this.c.equals(iabVar.c) && this.d.equals(iabVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
