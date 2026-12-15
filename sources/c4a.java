// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c4a {
    public static final c4a b;
    public final kv5 a;

    static {
        zz8 zz8Var = new zz8((byte) 10);
        zz8Var.b = kv5.p(2, 1, 5);
        b = new c4a(zz8Var);
    }

    public c4a(zz8 zz8Var) {
        this.a = (kv5) zz8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c4a) && this.a.equals(((c4a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
