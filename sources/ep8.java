// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ep8 extends hn5 {
    public final String b;
    public final byte[] c;

    public ep8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ep8.class != obj.getClass()) {
            return false;
        }
        ep8 ep8Var = (ep8) obj;
        return this.b.equals(ep8Var.b) && Arrays.equals(this.c, ep8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + sr2.k(527, 31, this.b);
    }

    @Override // hn5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
