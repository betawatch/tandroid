// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p0a {
    public static final p0a b;
    public final ws5 a;

    static {
        v59 v59Var = new v59((byte) 7);
        v59Var.b = ws5.p(2, 1, 5);
        b = new p0a(v59Var);
    }

    public p0a(v59 v59Var) {
        this.a = (ws5) v59Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof p0a) && this.a.equals(((p0a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
