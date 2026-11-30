// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ji0 extends vm5 {
    public final byte[] b;

    public ji0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ji0.class != obj.getClass()) {
            return false;
        }
        ji0 ji0Var = (ji0) obj;
        return this.a.equals(ji0Var.a) && Arrays.equals(this.b, ji0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + ks2.j(527, 31, this.a);
    }
}
