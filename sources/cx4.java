// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cx4 extends wo5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public cx4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || cx4.class != obj.getClass()) {
            return false;
        }
        cx4 cx4Var = (cx4) obj;
        return Objects.equals(this.b, cx4Var.b) && this.c.equals(cx4Var.c) && this.d.equals(cx4Var.d) && Arrays.equals(this.e, cx4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + et2.j(et2.j((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // wo5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
