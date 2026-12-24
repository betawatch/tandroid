// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class el0 extends iy5 {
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
        return Arrays.hashCode(this.b) + ax2.k(527, 31, this.a);
    }
}
