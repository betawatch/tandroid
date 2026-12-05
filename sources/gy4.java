// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gy4 extends zp5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public gy4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || gy4.class != obj.getClass()) {
            return false;
        }
        gy4 gy4Var = (gy4) obj;
        return Objects.equals(this.b, gy4Var.b) && this.c.equals(gy4Var.c) && this.d.equals(gy4Var.d) && Arrays.equals(this.e, gy4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + zt2.j(zt2.j((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // zp5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
