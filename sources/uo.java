// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uo {
    public final int a;
    public final no b;
    public final ko c;
    public final String d;

    public uo(no noVar, ko koVar, String str) {
        this.b = noVar;
        this.c = koVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{noVar, koVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uo)) {
            return false;
        }
        uo uoVar = (uo) obj;
        return p1f.a(this.b, uoVar.b) && p1f.a(this.c, uoVar.c) && p1f.a(this.d, uoVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
