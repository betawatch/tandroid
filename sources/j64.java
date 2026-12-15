// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j64 {
    public final n64 a;
    public final byte[] b;

    public j64(n64 n64Var, byte[] bArr) {
        if (n64Var == null) {
            xad.f("encoding is null");
            throw null;
        }
        if (bArr == null) {
            xad.f("bytes is null");
            throw null;
        }
        this.a = n64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j64)) {
            return false;
        }
        j64 j64Var = (j64) obj;
        if (this.a.equals(j64Var.a)) {
            return Arrays.equals(this.b, j64Var.b);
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
