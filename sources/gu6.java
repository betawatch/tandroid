// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gu6 {
    public final boolean a;
    public final String b;
    public final String c;

    public gu6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gu6.class != obj.getClass()) {
            return false;
        }
        gu6 gu6Var = (gu6) obj;
        return this.a == gu6Var.a && Objects.equals(this.b, gu6Var.b) && Objects.equals(this.c, gu6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
