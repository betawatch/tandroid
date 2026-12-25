// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ia4 {
    public final pa4 a;
    public final byte[] b;

    public ia4(pa4 pa4Var, byte[] bArr) {
        if (pa4Var == null) {
            pod.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            pod.j("bytes is null");
            throw null;
        }
        this.a = pa4Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia4)) {
            return false;
        }
        ia4 ia4Var = (ia4) obj;
        if (this.a.equals(ia4Var.a)) {
            return Arrays.equals(this.b, ia4Var.b);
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
