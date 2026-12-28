// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hk0 extends ks5 {
    public final byte[] b;

    public hk0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hk0.class != obj.getClass()) {
            return false;
        }
        hk0 hk0Var = (hk0) obj;
        return this.a.equals(hk0Var.a) && Arrays.equals(this.b, hk0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + du2.k(527, 31, this.a);
    }
}
