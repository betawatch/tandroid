// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
