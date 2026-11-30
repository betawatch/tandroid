// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gw4 extends zn5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public gw4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || gw4.class != obj.getClass()) {
            return false;
        }
        gw4 gw4Var = (gw4) obj;
        return Objects.equals(this.b, gw4Var.b) && this.c.equals(gw4Var.c) && this.d.equals(gw4Var.d) && Arrays.equals(this.e, gw4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + ls2.j(ls2.j((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // zn5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
