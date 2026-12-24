// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i64 {
    public final m64 a;
    public final byte[] b;

    public i64(m64 m64Var, byte[] bArr) {
        if (m64Var == null) {
            hed.e("encoding is null");
            throw null;
        }
        if (bArr == null) {
            hed.e("bytes is null");
            throw null;
        }
        this.a = m64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i64)) {
            return false;
        }
        i64 i64Var = (i64) obj;
        if (this.a.equals(i64Var.a)) {
            return Arrays.equals(this.b, i64Var.b);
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
