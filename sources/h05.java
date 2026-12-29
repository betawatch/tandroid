// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h05 extends ms5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public h05(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || h05.class != obj.getClass()) {
            return false;
        }
        h05 h05Var = (h05) obj;
        return Objects.equals(this.b, h05Var.b) && this.c.equals(h05Var.c) && this.d.equals(h05Var.d) && Arrays.equals(this.e, h05Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + eu2.k(eu2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // ms5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
