// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i35 extends bx5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public i35(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i35.class != obj.getClass()) {
            return false;
        }
        i35 i35Var = (i35) obj;
        return Objects.equals(this.b, i35Var.b) && this.c.equals(i35Var.c) && this.d.equals(i35Var.d) && Arrays.equals(this.e, i35Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + xv2.k(xv2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // bx5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
