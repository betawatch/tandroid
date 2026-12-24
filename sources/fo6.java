// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fo6 {
    public final long a;
    public final float b;
    public final long c;

    public fo6(eo6 eo6Var) {
        this.a = eo6Var.a;
        this.b = eo6Var.b;
        this.c = eo6Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo6)) {
            return false;
        }
        fo6 fo6Var = (fo6) obj;
        return this.a == fo6Var.a && this.b == fo6Var.b && this.c == fo6Var.c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c));
    }
}
