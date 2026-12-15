// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k64 {
    public final o64 a;
    public final byte[] b;

    public k64(o64 o64Var, byte[] bArr) {
        if (o64Var == null) {
            bbd.f("encoding is null");
            throw null;
        }
        if (bArr == null) {
            bbd.f("bytes is null");
            throw null;
        }
        this.a = o64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k64)) {
            return false;
        }
        k64 k64Var = (k64) obj;
        if (this.a.equals(k64Var.a)) {
            return Arrays.equals(this.b, k64Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
