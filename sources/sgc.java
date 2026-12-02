// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sgc extends rp5 {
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
        int j = wt2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // rp5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
