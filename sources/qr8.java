// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
