// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mv5 extends sp5 {
    public final String b;
    public final String c;
    public final String d;

    public mv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mv5.class != obj.getClass()) {
            return false;
        }
        mv5 mv5Var = (mv5) obj;
        return this.c.equals(mv5Var.c) && this.b.equals(mv5Var.b) && this.d.equals(mv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + zt2.i(zt2.i(527, 31, this.b), 31, this.c);
    }

    @Override // sp5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
