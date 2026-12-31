// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class r44 {
    public final y44 a;
    public final byte[] b;

    public r44(y44 y44Var, byte[] bArr) {
        if (y44Var == null) {
            scg.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            scg.i("bytes is null");
            throw null;
        }
        this.a = y44Var;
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
