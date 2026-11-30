// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dp8 extends vm5 {
    public final String b;
    public final byte[] c;

    public dp8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dp8.class != obj.getClass()) {
            return false;
        }
        dp8 dp8Var = (dp8) obj;
        return this.b.equals(dp8Var.b) && Arrays.equals(this.c, dp8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ks2.j(527, 31, this.b);
    }

    @Override // vm5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
