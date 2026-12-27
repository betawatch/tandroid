// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ea4 {
    public final la4 a;
    public final byte[] b;

    public ea4(la4 la4Var, byte[] bArr) {
        if (la4Var == null) {
            yaf.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            yaf.i("bytes is null");
            throw null;
        }
        this.a = la4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea4)) {
            return false;
        }
        ea4 ea4Var = (ea4) obj;
        if (this.a.equals(ea4Var.a)) {
            return Arrays.equals(this.b, ea4Var.b);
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
