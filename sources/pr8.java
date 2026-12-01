// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pr8 extends xo5 {
    public final String b;
    public final byte[] c;

    public pr8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pr8.class != obj.getClass()) {
            return false;
        }
        pr8 pr8Var = (pr8) obj;
        return this.b.equals(pr8Var.b) && Arrays.equals(this.c, pr8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + et2.j(527, 31, this.b);
    }

    @Override // xo5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
