// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c3a {
    public static final c3a b;
    public final ou5 a;

    static {
        n19 n19Var = new n19((byte) 9);
        n19Var.b = ou5.p(2, 1, 5);
        b = new c3a(n19Var);
    }

    public c3a(n19 n19Var) {
        this.a = (ou5) n19Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c3a) && this.a.equals(((c3a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
