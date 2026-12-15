// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class acb {
    public final String a;
    public final av5 b;
    public final av5 c;
    public final av5 d;

    public acb(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = av5.b(hashMap);
        this.c = av5.b(hashMap2);
        this.d = av5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acb)) {
            return false;
        }
        acb acbVar = (acb) obj;
        return Objects.equals(this.a, acbVar.a) && this.b.equals(acbVar.b) && this.c.equals(acbVar.c) && this.d.equals(acbVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
