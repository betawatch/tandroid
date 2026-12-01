// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qr8 extends wo5 {
    public final String b;
    public final byte[] c;

    public qr8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qr8.class != obj.getClass()) {
            return false;
        }
        qr8 qr8Var = (qr8) obj;
        return this.b.equals(qr8Var.b) && Arrays.equals(this.c, qr8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + et2.j(527, 31, this.b);
    }

    @Override // wo5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
