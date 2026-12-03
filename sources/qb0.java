// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qb0 {
    public final String a;
    public final byte[] b;
    public final vr8 c;

    public qb0(String str, byte[] bArr, vr8 vr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = vr8Var;
    }

    public static n17 a() {
        n17 n17Var = new n17((byte) 8);
        n17Var.d = vr8.a;
        return n17Var;
    }

    public final qb0 b(vr8 vr8Var) {
        n17 a = a();
        a.o0(this.a);
        if (vr8Var == null) {
            g7d.j("Null priority");
            return null;
        }
        a.d = vr8Var;
        a.c = this.b;
        return a.v();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qb0) {
            qb0 qb0Var = (qb0) obj;
            if (this.a.equals(qb0Var.a) && Arrays.equals(this.b, qb0Var.b) && this.c.equals(qb0Var.c)) {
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
        return z00.k(sb, encodeToString, ")");
    }
}
