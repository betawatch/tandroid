// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qc0 {
    public final String a;
    public final byte[] b;
    public final xr8 c;

    public qc0(String str, byte[] bArr, xr8 xr8Var) {
        this.a = str;
        this.b = bArr;
        this.c = xr8Var;
    }

    public static f17 a() {
        f17 f17Var = new f17((byte) 9);
        f17Var.d = xr8.a;
        return f17Var;
    }

    public final qc0 b(xr8 xr8Var) {
        f17 a = a();
        a.l0(this.a);
        if (xr8Var == null) {
            scg.i("Null priority");
            return null;
        }
        a.d = xr8Var;
        a.c = this.b;
        return a.n();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qc0) {
            qc0 qc0Var = (qc0) obj;
            if (this.a.equals(qc0Var.a) && Arrays.equals(this.b, qc0Var.b) && this.c.equals(qc0Var.c)) {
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
        return c50.k(sb, encodeToString, ")");
    }
}
