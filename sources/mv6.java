// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mv6 {
    public final boolean a;
    public final String b;
    public final String c;

    public mv6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mv6.class != obj.getClass()) {
            return false;
        }
        mv6 mv6Var = (mv6) obj;
        return this.a == mv6Var.a && Objects.equals(this.b, mv6Var.b) && Objects.equals(this.c, mv6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
