// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fs8 extends rp5 {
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
        return Arrays.hashCode(this.c) + wt2.j(527, 31, this.b);
    }

    @Override // rp5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
