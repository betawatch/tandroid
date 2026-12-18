// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r29 extends bx5 {
    public final String b;
    public final byte[] c;

    public r29(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r29.class != obj.getClass()) {
            return false;
        }
        r29 r29Var = (r29) obj;
        return this.b.equals(r29Var.b) && Arrays.equals(this.c, r29Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + xv2.k(527, 31, this.b);
    }

    @Override // bx5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
