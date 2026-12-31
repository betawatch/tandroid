// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hs8 extends fp5 {
    public final String b;
    public final byte[] c;

    public hs8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hs8.class != obj.getClass()) {
            return false;
        }
        hs8 hs8Var = (hs8) obj;
        return this.b.equals(hs8Var.b) && Arrays.equals(this.c, hs8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + os2.k(527, 31, this.b);
    }

    @Override // fp5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
