// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fs5 implements lm7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public fs5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // lm7
    public final is4 a() {
        return null;
    }

    @Override // lm7
    public final void b(tz6 tz6Var) {
        String str = this.b;
        if (str != null) {
            tz6Var.a = str;
        }
    }

    @Override // lm7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fs5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((fs5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ss9.k(n4c.l("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
