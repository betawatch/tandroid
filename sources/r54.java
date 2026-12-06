// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r54 {
    public final v54 a;
    public final byte[] b;

    public r54(v54 v54Var, byte[] bArr) {
        if (v54Var == null) {
            i8d.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            i8d.i("bytes is null");
            throw null;
        }
        this.a = v54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r54)) {
            return false;
        }
        r54 r54Var = (r54) obj;
        if (this.a.equals(r54Var.a)) {
            return Arrays.equals(this.b, r54Var.b);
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
