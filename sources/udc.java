// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class udc extends qn5 {
    public final String b;
    public final String c;

    public udc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || udc.class != obj.getClass()) {
            return false;
        }
        udc udcVar = (udc) obj;
        return this.a.equals(udcVar.a) && Objects.equals(this.b, udcVar.b) && this.c.equals(udcVar.c);
    }

    public final int hashCode() {
        int j = ht2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // qn5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
