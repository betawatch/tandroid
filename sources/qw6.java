// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qw6 {
    public final boolean a;
    public final String b;
    public final String c;

    public qw6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qw6.class != obj.getClass()) {
            return false;
        }
        qw6 qw6Var = (qw6) obj;
        return this.a == qw6Var.a && Objects.equals(this.b, qw6Var.b) && Objects.equals(this.c, qw6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
