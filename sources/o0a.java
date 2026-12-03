// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o0a {
    public static final o0a b;
    public final us5 a;

    static {
        u59 u59Var = new u59((byte) 7);
        u59Var.b = us5.p(2, 1, 5);
        b = new o0a(u59Var);
    }

    public o0a(u59 u59Var) {
        this.a = (us5) u59Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o0a) && this.a.equals(((o0a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
