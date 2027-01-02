// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pc0 {
    public final String a;
    public final byte[] b;
    public final uo8 c;

    public pc0(String str, byte[] bArr, uo8 uo8Var) {
        this.a = str;
        this.b = bArr;
        this.c = uo8Var;
    }

    public static yy6 a() {
        yy6 yy6Var = new yy6((byte) 9);
        yy6Var.d = uo8.a;
        return yy6Var;
    }

    public final pc0 b(uo8 uo8Var) {
        yy6 a = a();
        a.n0(this.a);
        if (uo8Var == null) {
            tag.j("Null priority");
            return null;
        }
        a.d = uo8Var;
        a.c = this.b;
        return a.q();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pc0) {
            pc0 pc0Var = (pc0) obj;
            if (this.a.equals(pc0Var.a) && Arrays.equals(this.b, pc0Var.b) && this.c.equals(pc0Var.c)) {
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
        return b50.k(sb, encodeToString, ")");
    }
}
