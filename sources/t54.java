// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t54 {
    public final x54 a;
    public final byte[] b;

    public t54(x54 x54Var, byte[] bArr) {
        if (x54Var == null) {
            t8d.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            t8d.i("bytes is null");
            throw null;
        }
        this.a = x54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t54)) {
            return false;
        }
        t54 t54Var = (t54) obj;
        if (this.a.equals(t54Var.a)) {
            return Arrays.equals(this.b, t54Var.b);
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
