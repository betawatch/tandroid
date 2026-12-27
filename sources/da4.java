// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class da4 {
    public final ka4 a;
    public final byte[] b;

    public da4(ka4 ka4Var, byte[] bArr) {
        if (ka4Var == null) {
            j9f.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            j9f.i("bytes is null");
            throw null;
        }
        this.a = ka4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da4)) {
            return false;
        }
        da4 da4Var = (da4) obj;
        if (this.a.equals(da4Var.a)) {
            return Arrays.equals(this.b, da4Var.b);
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
