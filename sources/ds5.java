// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ds5 implements jm7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public ds5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // jm7
    public final is4 a() {
        return null;
    }

    @Override // jm7
    public final void b(rz6 rz6Var) {
        String str = this.b;
        if (str != null) {
            rz6Var.a = str;
        }
    }

    @Override // jm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ds5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((ds5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return qs9.k(l4c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
