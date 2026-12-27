// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ld0 {
    public final String a;
    public final byte[] b;
    public final q39 c;

    public ld0(String str, byte[] bArr, q39 q39Var) {
        this.a = str;
        this.b = bArr;
        this.c = q39Var;
    }

    public static ta7 a() {
        ta7 ta7Var = new ta7((byte) 8);
        ta7Var.d = q39.a;
        return ta7Var;
    }

    public final ld0 b(q39 q39Var) {
        ta7 a = a();
        a.p0(this.a);
        if (q39Var == null) {
            yaf.i("Null priority");
            return null;
        }
        a.d = q39Var;
        a.c = this.b;
        return a.q();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ld0) {
            ld0 ld0Var = (ld0) obj;
            if (this.a.equals(ld0Var.a) && Arrays.equals(this.b, ld0Var.b) && this.c.equals(ld0Var.c)) {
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
        return w50.k(sb, encodeToString, ")");
    }
}
