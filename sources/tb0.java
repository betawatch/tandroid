// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tb0 {
    public final String a;
    public final byte[] b;
    public final dp8 c;

    public tb0(String str, byte[] bArr, dp8 dp8Var) {
        this.a = str;
        this.b = bArr;
        this.c = dp8Var;
    }

    public static oz6 a() {
        oz6 oz6Var = new oz6((byte) 8);
        oz6Var.d = dp8.a;
        return oz6Var;
    }

    public final tb0 b(dp8 dp8Var) {
        oz6 a = a();
        a.k0(this.a);
        if (dp8Var == null) {
            w3d.j("Null priority");
            return null;
        }
        a.d = dp8Var;
        a.c = this.b;
        return a.u();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tb0) {
            tb0 tb0Var = (tb0) obj;
            if (this.a.equals(tb0Var.a) && Arrays.equals(this.b, tb0Var.b) && this.c.equals(tb0Var.c)) {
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
        return b10.k(sb, encodeToString, ")");
    }
}
