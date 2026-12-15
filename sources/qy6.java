// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qy6 {
    public final boolean a;
    public final String b;
    public final String c;

    public qy6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qy6.class != obj.getClass()) {
            return false;
        }
        qy6 qy6Var = (qy6) obj;
        return this.a == qy6Var.a && Objects.equals(this.b, qy6Var.b) && Objects.equals(this.c, qy6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
