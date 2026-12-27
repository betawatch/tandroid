// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bl0 extends xx5 {
    public final byte[] b;

    public bl0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl0.class != obj.getClass()) {
            return false;
        }
        bl0 bl0Var = (bl0) obj;
        return this.a.equals(bl0Var.a) && Arrays.equals(this.b, bl0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + rw2.k(527, 31, this.a);
    }
}
