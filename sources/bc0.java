// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bc0 {
    public final String a;
    public final byte[] b;
    public final ju8 c;

    public bc0(String str, byte[] bArr, ju8 ju8Var) {
        this.a = str;
        this.b = bArr;
        this.c = ju8Var;
    }

    public static x27 a() {
        x27 x27Var = new x27((byte) 8);
        x27Var.d = ju8.a;
        return x27Var;
    }

    public final bc0 b(ju8 ju8Var) {
        x27 a = a();
        a.m0(this.a);
        if (ju8Var == null) {
            t8d.i("Null priority");
            return null;
        }
        a.d = ju8Var;
        a.c = this.b;
        return a.u();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bc0) {
            bc0 bc0Var = (bc0) obj;
            if (this.a.equals(bc0Var.a) && Arrays.equals(this.b, bc0Var.b) && this.c.equals(bc0Var.c)) {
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
        return j10.k(sb, encodeToString, ")");
    }
}
