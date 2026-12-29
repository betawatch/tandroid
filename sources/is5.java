// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class is5 implements mn7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public is5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // mn7
    public final et4 a() {
        return null;
    }

    @Override // mn7
    public final void b(a17 a17Var) {
        String str = this.b;
        if (str != null) {
            a17Var.a = str;
        }
    }

    @Override // mn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || is5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((is5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return mob.k(mob.n("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
