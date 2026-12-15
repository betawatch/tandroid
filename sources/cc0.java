// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cc0 {
    public final String a;
    public final byte[] b;
    public final mv8 c;

    public cc0(String str, byte[] bArr, mv8 mv8Var) {
        this.a = str;
        this.b = bArr;
        this.c = mv8Var;
    }

    public static v37 a() {
        v37 v37Var = new v37((byte) 8);
        v37Var.d = mv8.a;
        return v37Var;
    }

    public final cc0 b(mv8 mv8Var) {
        v37 a = a();
        a.k0(this.a);
        if (mv8Var == null) {
            xad.f("Null priority");
            return null;
        }
        a.d = mv8Var;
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
