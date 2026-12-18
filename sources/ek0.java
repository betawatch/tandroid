// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ek0 extends bx5 {
    public final byte[] b;

    public ek0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ek0.class != obj.getClass()) {
            return false;
        }
        ek0 ek0Var = (ek0) obj;
        return this.a.equals(ek0Var.a) && Arrays.equals(this.b, ek0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + xv2.k(527, 31, this.a);
    }
}
