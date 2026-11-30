// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rm5 implements ah7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public rm5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // ah7
    public final ip4 a() {
        return null;
    }

    @Override // ah7
    public final void b(pu6 pu6Var) {
        String str = this.b;
        if (str != null) {
            pu6Var.a = str;
        }
    }

    @Override // ah7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rm5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((rm5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ck9.l(mqb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
