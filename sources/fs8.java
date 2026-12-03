// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fs8 extends sp5 {
    public final String b;
    public final byte[] c;

    public fs8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fs8.class != obj.getClass()) {
            return false;
        }
        fs8 fs8Var = (fs8) obj;
        return this.b.equals(fs8Var.b) && Arrays.equals(this.c, fs8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zt2.i(527, 31, this.b);
    }

    @Override // sp5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
