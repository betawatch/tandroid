// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nab {
    public final String a;
    public final String b;
    public final oab c;

    public nab(String str, String str2, oab oabVar) {
        this.a = str;
        this.b = str2;
        this.c = oabVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nab)) {
            return false;
        }
        nab nabVar = (nab) obj;
        return this.a.equals(nabVar.a) && this.b.equals(nabVar.b) && this.c.equals(nabVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
