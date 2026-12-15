// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cc0 {
    public final String a;
    public final byte[] b;
    public final pv8 c;

    public cc0(String str, byte[] bArr, pv8 pv8Var) {
        this.a = str;
        this.b = bArr;
        this.c = pv8Var;
    }

    public static y37 a() {
        y37 y37Var = new y37((byte) 8);
        y37Var.d = pv8.a;
        return y37Var;
    }

    public final cc0 b(pv8 pv8Var) {
        y37 a = a();
        a.k0(this.a);
        if (pv8Var == null) {
            bbd.f("Null priority");
            return null;
        }
        a.d = pv8Var;
        a.c = this.b;
        return a.r();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc0) {
            cc0 cc0Var = (cc0) obj;
            if (this.a.equals(cc0Var.a) && Arrays.equals(this.b, cc0Var.b) && this.c.equals(cc0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return o40.l(sb, encodeToString, ")");
    }
}
