// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jj0 extends qn5 {
    public final byte[] b;

    public jj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jj0.class != obj.getClass()) {
            return false;
        }
        jj0 jj0Var = (jj0) obj;
        return this.a.equals(jj0Var.a) && Arrays.equals(this.b, jj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ht2.j(527, 31, this.a);
    }
}
