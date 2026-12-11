// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fr5 implements il7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public fr5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
        String str = this.b;
        if (str != null) {
            sy6Var.a = str;
        }
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fr5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((fr5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return gp9.l(gwb.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
