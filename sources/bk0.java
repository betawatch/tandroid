// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bk0 extends fp5 {
    public final byte[] b;

    public bk0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bk0.class != obj.getClass()) {
            return false;
        }
        bk0 bk0Var = (bk0) obj;
        return this.a.equals(bk0Var.a) && Arrays.equals(this.b, bk0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + os2.k(527, 31, this.a);
    }
}
