// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class my4 extends gq5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public my4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || my4.class != obj.getClass()) {
            return false;
        }
        my4 my4Var = (my4) obj;
        return Objects.equals(this.b, my4Var.b) && this.c.equals(my4Var.c) && this.d.equals(my4Var.d) && Arrays.equals(this.e, my4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + gu2.i(gu2.i((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // gq5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
