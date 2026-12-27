// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h45 extends zx5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public h45(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || h45.class != obj.getClass()) {
            return false;
        }
        h45 h45Var = (h45) obj;
        return Objects.equals(this.b, h45Var.b) && this.c.equals(h45Var.c) && this.d.equals(h45Var.d) && Arrays.equals(this.e, h45Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + sw2.k(sw2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // zx5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
