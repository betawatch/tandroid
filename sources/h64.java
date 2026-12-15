// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class h64 {
    public final l64 a;
    public final byte[] b;

    public h64(l64 l64Var, byte[] bArr) {
        if (l64Var == null) {
            oad.f("encoding is null");
            throw null;
        }
        if (bArr == null) {
            oad.f("bytes is null");
            throw null;
        }
        this.a = l64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h64)) {
            return false;
        }
        h64 h64Var = (h64) obj;
        if (this.a.equals(h64Var.a)) {
            return Arrays.equals(this.b, h64Var.b);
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
