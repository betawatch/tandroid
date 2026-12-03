// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class m54 {
    public final q54 a;
    public final byte[] b;

    public m54(q54 q54Var, byte[] bArr) {
        if (q54Var == null) {
            h7d.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            h7d.j("bytes is null");
            throw null;
        }
        this.a = q54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m54)) {
            return false;
        }
        m54 m54Var = (m54) obj;
        if (this.a.equals(m54Var.a)) {
            return Arrays.equals(this.b, m54Var.b);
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
