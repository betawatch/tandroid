// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m54 {
    public final q54 a;
    public final byte[] b;

    public m54(q54 q54Var, byte[] bArr) {
        if (q54Var == null) {
            g7d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            g7d.j("bytes is null");
            throw null;
        }
        this.a = q54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m54)) {
            return false;
        }
        m54 m54Var = (m54) obj;
        if (this.a.equals(m54Var.a)) {
            return Arrays.equals(this.b, m54Var.b);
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
