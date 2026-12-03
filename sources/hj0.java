// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hj0 extends qp5 {
    public final byte[] b;

    public hj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hj0.class != obj.getClass()) {
            return false;
        }
        hj0 hj0Var = (hj0) obj;
        return this.a.equals(hj0Var.a) && Arrays.equals(this.b, hj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + wt2.j(527, 31, this.a);
    }
}
