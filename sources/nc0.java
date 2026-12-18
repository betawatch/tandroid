// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nc0 {
    public final String a;
    public final byte[] b;
    public final i29 c;

    public nc0(String str, byte[] bArr, i29 i29Var) {
        this.a = str;
        this.b = bArr;
        this.c = i29Var;
    }

    public static p97 a() {
        p97 p97Var = new p97((byte) 8);
        p97Var.d = i29.a;
        return p97Var;
    }

    public final nc0 b(i29 i29Var) {
        p97 a = a();
        a.p0(this.a);
        if (i29Var == null) {
            ild.c("Null priority");
            return null;
        }
        a.d = i29Var;
        a.c = this.b;
        return a.n();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nc0) {
            nc0 nc0Var = (nc0) obj;
            if (this.a.equals(nc0Var.a) && Arrays.equals(this.b, nc0Var.b) && this.c.equals(nc0Var.c)) {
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
        return y40.k(sb, encodeToString, ")");
    }
}
