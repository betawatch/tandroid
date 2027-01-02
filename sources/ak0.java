// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ak0 extends hn5 {
    public final byte[] b;

    public ak0(String str, byte[] bArr) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ak0.class != obj.getClass()) {
            return false;
        }
        ak0 ak0Var = (ak0) obj;
        return this.a.equals(ak0Var.a) && Arrays.equals(this.b, ak0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + sr2.k(527, 31, this.a);
    }
}
