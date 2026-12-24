// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ka4 {
    public final ra4 a;
    public final byte[] b;

    public ka4(ra4 ra4Var, byte[] bArr) {
        if (ra4Var == null) {
            uod.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            uod.j("bytes is null");
            throw null;
        }
        this.a = ra4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka4)) {
            return false;
        }
        ka4 ka4Var = (ka4) obj;
        if (this.a.equals(ka4Var.a)) {
            return Arrays.equals(this.b, ka4Var.b);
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
