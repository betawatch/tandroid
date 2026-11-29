// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mn5 implements wh7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public mn5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
        String str = this.b;
        if (str != null) {
            jv6Var.a = str;
        }
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mn5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((mn5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return mk9.l(yqb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
