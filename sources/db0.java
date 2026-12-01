// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class db0 {
    public final String a;
    public final byte[] b;
    public final hr8 c;

    public db0(String str, byte[] bArr, hr8 hr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = hr8Var;
    }

    public static u07 a() {
        u07 u07Var = new u07((byte) 8);
        u07Var.d = hr8.a;
        return u07Var;
    }

    public final db0 b(hr8 hr8Var) {
        u07 a = a();
        a.o0(this.a);
        if (hr8Var == null) {
            u5d.j("Null priority");
            return null;
        }
        a.d = hr8Var;
        a.c = this.b;
        return a.v();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof db0) {
            db0 db0Var = (db0) obj;
            if (this.a.equals(db0Var.a) && Arrays.equals(this.b, db0Var.b) && this.c.equals(db0Var.c)) {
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
        return m00.k(sb, encodeToString, ")");
    }
}
