// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bwc extends iy5 {
    public final String b;
    public final String c;

    public bwc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bwc.class != obj.getClass()) {
            return false;
        }
        bwc bwcVar = (bwc) obj;
        return this.a.equals(bwcVar.a) && Objects.equals(this.b, bwcVar.b) && this.c.equals(bwcVar.c);
    }

    public final int hashCode() {
        int k = ax2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // iy5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
