// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bl0 extends zx5 {
    public final byte[] b;

    public bl0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl0.class != obj.getClass()) {
            return false;
        }
        bl0 bl0Var = (bl0) obj;
        return this.a.equals(bl0Var.a) && Arrays.equals(this.b, bl0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + sw2.k(527, 31, this.a);
    }
}
