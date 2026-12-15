// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dcb {
    public final String a;
    public final String b;
    public final ecb c;

    public dcb(String str, String str2, ecb ecbVar) {
        this.a = str;
        this.b = str2;
        this.c = ecbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dcb)) {
            return false;
        }
        dcb dcbVar = (dcb) obj;
        return this.a.equals(dcbVar.a) && this.b.equals(dcbVar.b) && this.c.equals(dcbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
