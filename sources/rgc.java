// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rgc extends qp5 {
    public final String b;
    public final String c;

    public rgc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rgc.class != obj.getClass()) {
            return false;
        }
        rgc rgcVar = (rgc) obj;
        return this.a.equals(rgcVar.a) && Objects.equals(this.b, rgcVar.b) && this.c.equals(rgcVar.c);
    }

    public final int hashCode() {
        int j = wt2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // qp5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
