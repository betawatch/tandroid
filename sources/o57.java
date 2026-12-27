// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o57 {
    public final boolean a;
    public final String b;
    public final String c;

    public o57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o57.class != obj.getClass()) {
            return false;
        }
        o57 o57Var = (o57) obj;
        return this.a == o57Var.a && Objects.equals(this.b, o57Var.b) && Objects.equals(this.c, o57Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
