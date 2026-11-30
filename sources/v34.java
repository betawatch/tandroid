// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class v34 {
    public final z34 a;
    public final byte[] b;

    public v34(z34 z34Var, byte[] bArr) {
        if (z34Var == null) {
            p4d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            p4d.j("bytes is null");
            throw null;
        }
        this.a = z34Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v34)) {
            return false;
        }
        v34 v34Var = (v34) obj;
        if (this.a.equals(v34Var.a)) {
            return Arrays.equals(this.b, v34Var.b);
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
