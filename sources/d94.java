// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d94 {
    public final k94 a;
    public final byte[] b;

    public d94(k94 k94Var, byte[] bArr) {
        if (k94Var == null) {
            ild.c("encoding is null");
            throw null;
        }
        if (bArr == null) {
            ild.c("bytes is null");
            throw null;
        }
        this.a = k94Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d94)) {
            return false;
        }
        d94 d94Var = (d94) obj;
        if (this.a.equals(d94Var.a)) {
            return Arrays.equals(this.b, d94Var.b);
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
