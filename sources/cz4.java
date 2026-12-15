// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cz4 extends es5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public cz4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || cz4.class != obj.getClass()) {
            return false;
        }
        cz4 cz4Var = (cz4) obj;
        return Objects.equals(this.b, cz4Var.b) && this.c.equals(cz4Var.c) && this.d.equals(cz4Var.d) && Arrays.equals(this.e, cz4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + zu2.h(zu2.h((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // es5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
