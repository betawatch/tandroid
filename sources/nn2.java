// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nn2 extends vm5 {
    public final String b;
    public final String c;
    public final String d;

    public nn2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nn2.class != obj.getClass()) {
            return false;
        }
        nn2 nn2Var = (nn2) obj;
        return this.c.equals(nn2Var.c) && this.b.equals(nn2Var.b) && Objects.equals(this.d, nn2Var.d);
    }

    public final int hashCode() {
        int j = ks2.j(ks2.j(527, 31, this.b), 31, this.c);
        String str = this.d;
        return j + (str != null ? str.hashCode() : 0);
    }

    @Override // vm5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
