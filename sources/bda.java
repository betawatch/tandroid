// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bda {
    public static final bda b;
    public final f16 a;

    static {
        zl8 zl8Var = new zl8((byte) 17);
        zl8Var.b = f16.p(2, 1, 5);
        b = new bda(zl8Var);
    }

    public bda(zl8 zl8Var) {
        this.a = (f16) zl8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bda) && this.a.equals(((bda) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
