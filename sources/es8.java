// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class es8 extends qp5 {
    public final String b;
    public final byte[] c;

    public es8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || es8.class != obj.getClass()) {
            return false;
        }
        es8 es8Var = (es8) obj;
        return this.b.equals(es8Var.b) && Arrays.equals(this.c, es8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + wt2.j(527, 31, this.b);
    }

    @Override // qp5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
