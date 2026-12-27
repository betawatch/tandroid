// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ld0 {
    public final String a;
    public final byte[] b;
    public final q29 c;

    public ld0(String str, byte[] bArr, q29 q29Var) {
        this.a = str;
        this.b = bArr;
        this.c = q29Var;
    }

    public static fa7 a() {
        fa7 fa7Var = new fa7((byte) 8);
        fa7Var.d = q29.a;
        return fa7Var;
    }

    public final ld0 b(q29 q29Var) {
        fa7 a = a();
        a.p0(this.a);
        if (q29Var == null) {
            j9f.i("Null priority");
            return null;
        }
        a.d = q29Var;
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
