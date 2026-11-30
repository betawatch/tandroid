// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jdc extends vm5 {
    public final String b;
    public final String c;

    public jdc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jdc.class != obj.getClass()) {
            return false;
        }
        jdc jdcVar = (jdc) obj;
        return this.a.equals(jdcVar.a) && Objects.equals(this.b, jdcVar.b) && this.c.equals(jdcVar.c);
    }

    public final int hashCode() {
        int j = ks2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // vm5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
