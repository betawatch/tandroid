// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r44 {
    public final v44 a;
    public final byte[] b;

    public r44(v44 v44Var, byte[] bArr) {
        if (v44Var == null) {
            u5d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            u5d.j("bytes is null");
            throw null;
        }
        this.a = v44Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r44)) {
            return false;
        }
        r44 r44Var = (r44) obj;
        if (this.a.equals(r44Var.a)) {
            return Arrays.equals(this.b, r44Var.b);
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
