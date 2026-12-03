// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rb0 {
    public final String a;
    public final byte[] b;
    public final wr8 c;

    public rb0(String str, byte[] bArr, wr8 wr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = wr8Var;
    }

    public static p17 a() {
        p17 p17Var = new p17((byte) 8);
        p17Var.d = wr8.a;
        return p17Var;
    }

    public final rb0 b(wr8 wr8Var) {
        p17 a = a();
        a.o0(this.a);
        if (wr8Var == null) {
            h7d.j("Null priority");
            return null;
        }
        a.d = wr8Var;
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
