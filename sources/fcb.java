// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fcb {
    public final String a;
    public final String b;
    public final gcb c;

    public fcb(String str, String str2, gcb gcbVar) {
        this.a = str;
        this.b = str2;
        this.c = gcbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcb)) {
            return false;
        }
        fcb fcbVar = (fcb) obj;
        return this.a.equals(fcbVar.a) && this.b.equals(fcbVar.b) && this.c.equals(fcbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
