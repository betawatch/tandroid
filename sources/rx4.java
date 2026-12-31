// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rx4 extends fp5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public rx4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rx4.class != obj.getClass()) {
            return false;
        }
        rx4 rx4Var = (rx4) obj;
        return Objects.equals(this.b, rx4Var.b) && this.c.equals(rx4Var.c) && this.d.equals(rx4Var.d) && Arrays.equals(this.e, rx4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + os2.k(os2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // fp5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
