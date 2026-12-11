// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t2a {
    public static final t2a b;
    public final nu5 a;

    static {
        fu8 fu8Var = new fu8((byte) 11);
        fu8Var.b = nu5.p(2, 1, 5);
        b = new t2a(fu8Var);
    }

    public t2a(fu8 fu8Var) {
        this.a = (nu5) fu8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t2a) && this.a.equals(((t2a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
