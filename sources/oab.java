// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oab {
    public final String a;
    public final fu5 b;
    public final fu5 c;
    public final fu5 d;

    public oab(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = fu5.b(hashMap);
        this.c = fu5.b(hashMap2);
        this.d = fu5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oab)) {
            return false;
        }
        oab oabVar = (oab) obj;
        return Objects.equals(this.a, oabVar.a) && this.b.equals(oabVar.b) && this.c.equals(oabVar.c) && this.d.equals(oabVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
