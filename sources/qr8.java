// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
