// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lz4 extends us5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public lz4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || lz4.class != obj.getClass()) {
            return false;
        }
        lz4 lz4Var = (lz4) obj;
        return Objects.equals(this.b, lz4Var.b) && this.c.equals(lz4Var.c) && this.d.equals(lz4Var.d) && Arrays.equals(this.e, lz4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + xu2.h(xu2.h((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // us5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
