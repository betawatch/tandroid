// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e49 extends iy5 {
    public final String b;
    public final byte[] c;

    public e49(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e49.class != obj.getClass()) {
            return false;
        }
        e49 e49Var = (e49) obj;
        return this.b.equals(e49Var.b) && Arrays.equals(this.c, e49Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ax2.k(527, 31, this.b);
    }

    @Override // iy5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
