// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h2a {
    public static final h2a b;
    public final kt5 a;

    static {
        he9 he9Var = new he9((byte) 6);
        he9Var.b = kt5.p(2, 1, 5);
        b = new h2a(he9Var);
    }

    public h2a(he9 he9Var) {
        this.a = (kt5) he9Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h2a) && this.a.equals(((h2a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
