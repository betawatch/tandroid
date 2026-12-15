// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cc0 {
    public final String a;
    public final byte[] b;
    public final jv8 c;

    public cc0(String str, byte[] bArr, jv8 jv8Var) {
        this.a = str;
        this.b = bArr;
        this.c = jv8Var;
    }

    public static s37 a() {
        s37 s37Var = new s37((byte) 8);
        s37Var.d = jv8.a;
        return s37Var;
    }

    public final cc0 b(jv8 jv8Var) {
        s37 a = a();
        a.k0(this.a);
        if (jv8Var == null) {
            oad.f("Null priority");
            return null;
        }
        a.d = jv8Var;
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
