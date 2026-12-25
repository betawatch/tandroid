// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g57 {
    public final boolean a;
    public final String b;
    public final String c;

    public g57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g57.class != obj.getClass()) {
            return false;
        }
        g57 g57Var = (g57) obj;
        return this.a == g57Var.a && Objects.equals(this.b, g57Var.b) && Objects.equals(this.c, g57Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
