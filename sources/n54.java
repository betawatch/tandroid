// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n54 {
    public final r54 a;
    public final byte[] b;

    public n54(r54 r54Var, byte[] bArr) {
        if (r54Var == null) {
            b8d.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            b8d.i("bytes is null");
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
