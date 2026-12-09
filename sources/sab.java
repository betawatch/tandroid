// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sab {
    public final String a;
    public final gu5 b;
    public final gu5 c;
    public final gu5 d;

    public sab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = gu5.b(hashMap);
        this.c = gu5.b(hashMap2);
        this.d = gu5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sab)) {
            return false;
        }
        sab sabVar = (sab) obj;
        return Objects.equals(this.a, sabVar.a) && this.b.equals(sabVar.b) && this.c.equals(sabVar.c) && this.d.equals(sabVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
