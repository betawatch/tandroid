// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bv8 extends kr5 {
    public final String b;
    public final byte[] c;

    public bv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bv8.class != obj.getClass()) {
            return false;
        }
        bv8 bv8Var = (bv8) obj;
        return this.b.equals(bv8Var.b) && Arrays.equals(this.c, bv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + lu2.i(527, 31, this.b);
    }

    @Override // kr5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
