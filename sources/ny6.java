// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ny6 {
    public final boolean a;
    public final String b;
    public final String c;

    public ny6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ny6.class != obj.getClass()) {
            return false;
        }
        ny6 ny6Var = (ny6) obj;
        return this.a == ny6Var.a && Objects.equals(this.b, ny6Var.b) && Objects.equals(this.c, ny6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
