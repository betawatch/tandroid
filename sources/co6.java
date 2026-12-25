// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class co6 {
    public final long a;
    public final float b;
    public final long c;

    public co6(bo6 bo6Var) {
        this.a = bo6Var.a;
        this.b = bo6Var.b;
        this.c = bo6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co6)) {
            return false;
        }
        co6 co6Var = (co6) obj;
        return this.a == co6Var.a && this.b == co6Var.b && this.c == co6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
