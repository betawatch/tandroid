// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s34 {
    public final w34 a;
    public final byte[] b;

    public s34(w34 w34Var, byte[] bArr) {
        if (w34Var == null) {
            m6d.h("encoding is null");
            throw null;
        }
        if (bArr == null) {
            m6d.h("bytes is null");
            throw null;
        }
        this.a = w34Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s34)) {
            return false;
        }
        s34 s34Var = (s34) obj;
        if (this.a.equals(s34Var.a)) {
            return Arrays.equals(this.b, s34Var.b);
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
