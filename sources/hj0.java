// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hj0 extends rp5 {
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
