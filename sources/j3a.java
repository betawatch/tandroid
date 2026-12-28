// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j3a {
    public static final j3a b;
    public final pv5 a;

    static {
        f98 f98Var = new f98((byte) 20, false);
        f98Var.b = pv5.p(2, 1, 5);
        b = new j3a(f98Var);
    }

    public j3a(f98 f98Var) {
        this.a = (pv5) f98Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j3a) && this.a.equals(((j3a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
