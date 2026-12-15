// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class as5 implements fm7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public as5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // fm7
    public final fs4 a() {
        return null;
    }

    @Override // fm7
    public final void b(nz6 nz6Var) {
        String str = this.b;
        if (str != null) {
            nz6Var.a = str;
        }
    }

    @Override // fm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || as5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((as5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ms9.k(c4c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
