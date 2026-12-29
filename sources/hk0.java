// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hk0 extends ms5 {
    public final byte[] b;

    public hk0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hk0.class != obj.getClass()) {
            return false;
        }
        hk0 hk0Var = (hk0) obj;
        return this.a.equals(hk0Var.a) && Arrays.equals(this.b, hk0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + eu2.k(527, 31, this.a);
    }
}
