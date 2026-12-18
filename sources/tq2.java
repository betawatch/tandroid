// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tq2 extends bx5 {
    public final String b;
    public final String c;
    public final String d;

    public tq2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tq2.class != obj.getClass()) {
            return false;
        }
        tq2 tq2Var = (tq2) obj;
        return this.c.equals(tq2Var.c) && this.b.equals(tq2Var.b) && Objects.equals(this.d, tq2Var.d);
    }

    public final int hashCode() {
        int k = xv2.k(xv2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // bx5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
