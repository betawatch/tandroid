// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sgc extends sp5 {
    public final String b;
    public final String c;

    public sgc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sgc.class != obj.getClass()) {
            return false;
        }
        sgc sgcVar = (sgc) obj;
        return this.a.equals(sgcVar.a) && Objects.equals(this.b, sgcVar.b) && this.c.equals(sgcVar.c);
    }

    public final int hashCode() {
        int i = zt2.i(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // sp5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
