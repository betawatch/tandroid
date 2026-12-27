// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g45 extends xx5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public g45(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || g45.class != obj.getClass()) {
            return false;
        }
        g45 g45Var = (g45) obj;
        return Objects.equals(this.b, g45Var.b) && this.c.equals(g45Var.c) && this.d.equals(g45Var.d) && Arrays.equals(this.e, g45Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + rw2.k(rw2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // xx5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
