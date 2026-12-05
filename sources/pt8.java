// default package

import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pt8 extends zp5 {
    public final String b;
    public final byte[] c;

    public pt8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pt8.class != obj.getClass()) {
            return false;
        }
        pt8 pt8Var = (pt8) obj;
        return this.b.equals(pt8Var.b) && Arrays.equals(this.c, pt8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zt2.j(527, 31, this.b);
    }

    @Override // zp5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
