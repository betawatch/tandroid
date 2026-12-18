// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ttc extends bx5 {
    public final String b;
    public final String c;

    public ttc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ttc.class != obj.getClass()) {
            return false;
        }
        ttc ttcVar = (ttc) obj;
        return this.a.equals(ttcVar.a) && Objects.equals(this.b, ttcVar.b) && this.c.equals(ttcVar.c);
    }

    public final int hashCode() {
        int k = xv2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // bx5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
