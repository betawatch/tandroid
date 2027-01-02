// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dn5 implements rg7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public dn5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
        String str = this.b;
        if (str != null) {
            vu6Var.a = str;
        }
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dn5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((dn5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return dja.k(dja.n("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
