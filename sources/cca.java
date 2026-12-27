// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cca {
    public static final cca b;
    public final d16 a;

    static {
        zk8 zk8Var = new zk8((byte) 17);
        zk8Var.b = d16.p(2, 1, 5);
        b = new cca(zk8Var);
    }

    public cca(zk8 zk8Var) {
        this.a = (d16) zk8Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cca) && this.a.equals(((cca) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
