// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s44 {
    public final w44 a;
    public final byte[] b;

    public s44(w44 w44Var, byte[] bArr) {
        if (w44Var == null) {
            s5d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            s5d.j("bytes is null");
            throw null;
        }
        this.a = w44Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s44)) {
            return false;
        }
        s44 s44Var = (s44) obj;
        if (this.a.equals(s44Var.a)) {
            return Arrays.equals(this.b, s44Var.b);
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
