// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p64 {
    public final w64 a;
    public final byte[] b;

    public p64(w64 w64Var, byte[] bArr) {
        if (w64Var == null) {
            i3g.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            i3g.j("bytes is null");
            throw null;
        }
        this.a = w64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p64)) {
            return false;
        }
        p64 p64Var = (p64) obj;
        if (this.a.equals(p64Var.a)) {
            return Arrays.equals(this.b, p64Var.b);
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
