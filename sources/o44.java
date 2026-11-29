// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o44 {
    public final s44 a;
    public final byte[] b;

    public o44(s44 s44Var, byte[] bArr) {
        if (s44Var == null) {
            w3d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            w3d.j("bytes is null");
            throw null;
        }
        this.a = s44Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o44)) {
            return false;
        }
        o44 o44Var = (o44) obj;
        if (this.a.equals(o44Var.a)) {
            return Arrays.equals(this.b, o44Var.b);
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
