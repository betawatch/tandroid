// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
