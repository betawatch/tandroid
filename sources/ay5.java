// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ay5 implements at7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public ay5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final void b(j67 j67Var) {
        String str = this.b;
        if (str != null) {
            j67Var.a = str;
        }
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ay5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((ay5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return bxb.j(bxb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
