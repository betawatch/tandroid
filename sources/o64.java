// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o64 {
    public final v64 a;
    public final byte[] b;

    public o64(v64 v64Var, byte[] bArr) {
        if (v64Var == null) {
            i1g.h("encoding is null");
            throw null;
        }
        if (bArr == null) {
            i1g.h("bytes is null");
            throw null;
        }
        this.a = v64Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o64)) {
            return false;
        }
        o64 o64Var = (o64) obj;
        if (this.a.equals(o64Var.a)) {
            return Arrays.equals(this.b, o64Var.b);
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
