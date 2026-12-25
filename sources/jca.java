// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jca {
    public static final jca b;
    public final j16 a;

    static {
        r29 r29Var = new r29((byte) 11);
        r29Var.b = j16.p(2, 1, 5);
        b = new jca(r29Var);
    }

    public jca(r29 r29Var) {
        this.a = (j16) r29Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jca) && this.a.equals(((jca) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
