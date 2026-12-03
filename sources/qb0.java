// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qb0 {
    public final String a;
    public final byte[] b;
    public final wr8 c;

    public qb0(String str, byte[] bArr, wr8 wr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = wr8Var;
    }

    public static o17 a() {
        o17 o17Var = new o17((byte) 8);
        o17Var.d = wr8.a;
        return o17Var;
    }

    public final qb0 b(wr8 wr8Var) {
        o17 a = a();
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
