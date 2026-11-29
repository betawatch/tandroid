// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mp8 extends qn5 {
    public final String b;
    public final byte[] c;

    public mp8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mp8.class != obj.getClass()) {
            return false;
        }
        mp8 mp8Var = (mp8) obj;
        return this.b.equals(mp8Var.b) && Arrays.equals(this.c, mp8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ht2.j(527, 31, this.b);
    }

    @Override // qn5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
