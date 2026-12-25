// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class el0 extends ey5 {
    public final byte[] b;

    public el0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || el0.class != obj.getClass()) {
            return false;
        }
        el0 el0Var = (el0) obj;
        return this.a.equals(el0Var.a) && Arrays.equals(this.b, el0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + yw2.k(527, 31, this.a);
    }
}
