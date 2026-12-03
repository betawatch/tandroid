// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mp5 implements xj7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public mp5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // xj7
    public final cr4 a() {
        return null;
    }

    @Override // xj7
    public final void b(hx6 hx6Var) {
        String str = this.b;
        if (str != null) {
            hx6Var.a = str;
        }
    }

    @Override // xj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mp5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((mp5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return cn9.l(ttb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
