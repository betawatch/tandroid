// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cc0 {
    public final String a;
    public final byte[] b;
    public final nv8 c;

    public cc0(String str, byte[] bArr, nv8 nv8Var) {
        this.a = str;
        this.b = bArr;
        this.c = nv8Var;
    }

    public static w37 a() {
        w37 w37Var = new w37((byte) 8);
        w37Var.d = nv8.a;
        return w37Var;
    }

    public final cc0 b(nv8 nv8Var) {
        w37 a = a();
        a.k0(this.a);
        if (nv8Var == null) {
            zad.f("Null priority");
            return null;
        }
        a.d = nv8Var;
        a.c = this.b;
        return a.r();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc0) {
            cc0 cc0Var = (cc0) obj;
            if (this.a.equals(cc0Var.a) && Arrays.equals(this.b, cc0Var.b) && this.c.equals(cc0Var.c)) {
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
        return o40.l(sb, encodeToString, ")");
    }
}
