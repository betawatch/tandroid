// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ta0 {
    public final String a;
    public final byte[] b;
    public final cq8 c;

    public ta0(String str, byte[] bArr, cq8 cq8Var) {
        this.a = str;
        this.b = bArr;
        this.c = cq8Var;
    }

    public static wz6 a() {
        wz6 wz6Var = new wz6((byte) 8);
        wz6Var.d = cq8.a;
        return wz6Var;
    }

    public final ta0 b(cq8 cq8Var) {
        wz6 a = a();
        a.k0(this.a);
        if (cq8Var == null) {
            p4d.j("Null priority");
            return null;
        }
        a.d = cq8Var;
        a.c = this.b;
        return a.u();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ta0) {
            ta0 ta0Var = (ta0) obj;
            if (this.a.equals(ta0Var.a) && Arrays.equals(this.b, ta0Var.b) && this.c.equals(ta0Var.c)) {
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
        return b00.k(sb, encodeToString, ")");
    }
}
