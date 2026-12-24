// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sj0 extends us5 {
    public final byte[] b;

    public sj0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sj0.class != obj.getClass()) {
            return false;
        }
        sj0 sj0Var = (sj0) obj;
        return this.a.equals(sj0Var.a) && Arrays.equals(this.b, sj0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + xu2.h(527, 31, this.a);
    }
}
