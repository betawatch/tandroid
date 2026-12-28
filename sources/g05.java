// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g05 extends ks5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public g05(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || g05.class != obj.getClass()) {
            return false;
        }
        g05 g05Var = (g05) obj;
        return Objects.equals(this.b, g05Var.b) && this.c.equals(g05Var.c) && this.d.equals(g05Var.d) && Arrays.equals(this.e, g05Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + du2.k(du2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // ks5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
