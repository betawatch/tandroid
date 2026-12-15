// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tj0 extends gs5 {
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
