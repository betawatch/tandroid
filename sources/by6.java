// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class by6 {
    public final boolean a;
    public final String b;
    public final String c;

    public by6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || by6.class != obj.getClass()) {
            return false;
        }
        by6 by6Var = (by6) obj;
        return this.a == by6Var.a && Objects.equals(this.b, by6Var.b) && Objects.equals(this.c, by6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
