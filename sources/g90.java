// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class g90 extends a13 {
    public final String a;
    public final byte[] b;

    public g90(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a13)) {
            return false;
        }
        a13 a13Var = (a13) obj;
        g90 g90Var = (g90) a13Var;
        if (!this.a.equals(g90Var.a)) {
            return false;
        }
        if (a13Var instanceof g90) {
            g90Var = (g90) a13Var;
        }
        return Arrays.equals(this.b, g90Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + "}";
    }
}
