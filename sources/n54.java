// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class n54 {
    public final r54 a;
    public final byte[] b;

    public n54(r54 r54Var, byte[] bArr) {
        if (r54Var == null) {
            h7d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            h7d.j("bytes is null");
            throw null;
        }
        this.a = r54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n54)) {
            return false;
        }
        n54 n54Var = (n54) obj;
        if (this.a.equals(n54Var.a)) {
            return Arrays.equals(this.b, n54Var.b);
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
