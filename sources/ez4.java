// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ez4 extends gs5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public ez4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || ez4.class != obj.getClass()) {
            return false;
        }
        ez4 ez4Var = (ez4) obj;
        return Objects.equals(this.b, ez4Var.b) && this.c.equals(ez4Var.c) && this.d.equals(ez4Var.d) && Arrays.equals(this.e, ez4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + zu2.h(zu2.h((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // gs5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
