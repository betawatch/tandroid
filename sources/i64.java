// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class i64 {
    public final m64 a;
    public final byte[] b;

    public i64(m64 m64Var, byte[] bArr) {
        if (m64Var == null) {
            hed.f("encoding is null");
            throw null;
        }
        if (bArr == null) {
            hed.f("bytes is null");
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
