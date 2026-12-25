// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e39 extends ey5 {
    public final String b;
    public final byte[] c;

    public e39(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e39.class != obj.getClass()) {
            return false;
        }
        e39 e39Var = (e39) obj;
        return this.b.equals(e39Var.b) && Arrays.equals(this.c, e39Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + yw2.k(527, 31, this.b);
    }

    @Override // ey5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
