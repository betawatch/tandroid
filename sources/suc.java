// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class suc extends ey5 {
    public final String b;
    public final String c;

    public suc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || suc.class != obj.getClass()) {
            return false;
        }
        suc sucVar = (suc) obj;
        return this.a.equals(sucVar.a) && Objects.equals(this.b, sucVar.b) && this.c.equals(sucVar.c);
    }

    public final int hashCode() {
        int k = yw2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // ey5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
