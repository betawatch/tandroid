// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mv8 extends ks5 {
    public final String b;
    public final byte[] c;

    public mv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mv8.class != obj.getClass()) {
            return false;
        }
        mv8 mv8Var = (mv8) obj;
        return this.b.equals(mv8Var.b) && Arrays.equals(this.c, mv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + du2.k(527, 31, this.b);
    }

    @Override // ks5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
