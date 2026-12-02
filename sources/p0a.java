// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
