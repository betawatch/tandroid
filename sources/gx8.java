// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gx8 extends ms5 {
    public final String b;
    public final byte[] c;

    public gx8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gx8.class != obj.getClass()) {
            return false;
        }
        gx8 gx8Var = (gx8) obj;
        return this.b.equals(gx8Var.b) && Arrays.equals(this.c, gx8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + eu2.k(527, 31, this.b);
    }

    @Override // ms5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
