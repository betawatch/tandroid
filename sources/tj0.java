// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class tj0 extends hs5 {
    public final byte[] b;

    public tj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tj0.class != obj.getClass()) {
            return false;
        }
        tj0 tj0Var = (tj0) obj;
        return this.a.equals(tj0Var.a) && Arrays.equals(this.b, tj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + zu2.h(527, 31, this.a);
    }
}
