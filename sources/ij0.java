// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ij0 extends sp5 {
    public final byte[] b;

    public ij0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ij0.class != obj.getClass()) {
            return false;
        }
        ij0 ij0Var = (ij0) obj;
        return this.a.equals(ij0Var.a) && Arrays.equals(this.b, ij0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + zt2.i(527, 31, this.a);
    }
}
