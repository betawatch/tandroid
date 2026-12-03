// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p0a {
    public static final p0a b;
    public final vs5 a;

    static {
        v59 v59Var = new v59((byte) 7);
        v59Var.b = vs5.p(2, 1, 5);
        b = new p0a(v59Var);
    }

    public p0a(v59 v59Var) {
        this.a = (vs5) v59Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p0a) && this.a.equals(((p0a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
