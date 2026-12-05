// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rb0 {
    public final String a;
    public final byte[] b;
    public final gt8 c;

    public rb0(String str, byte[] bArr, gt8 gt8Var) {
        this.a = str;
        this.b = bArr;
        this.c = gt8Var;
    }

    public static z17 a() {
        z17 z17Var = new z17((byte) 8);
        z17Var.d = gt8.a;
        return z17Var;
    }

    public final rb0 b(gt8 gt8Var) {
        z17 a = a();
        a.o0(this.a);
        if (gt8Var == null) {
            b8d.i("Null priority");
            return null;
        }
        a.d = gt8Var;
        a.c = this.b;
        return a.v();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rb0) {
            rb0 rb0Var = (rb0) obj;
            if (this.a.equals(rb0Var.a) && Arrays.equals(this.b, rb0Var.b) && this.c.equals(rb0Var.c)) {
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
        return a10.k(sb, encodeToString, ")");
    }
}
