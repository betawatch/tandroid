// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
