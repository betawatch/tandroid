// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qs5 implements nn7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public qs5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final void b(v07 v07Var) {
        String str = this.b;
        if (str != null) {
            v07Var.a = str;
        }
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qs5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((qs5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return nu9.l(m0c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
