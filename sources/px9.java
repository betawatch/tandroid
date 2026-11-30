// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class px9 {
    public static final px9 b;
    public final aq5 a;

    static {
        t29 t29Var = new t29((byte) 7);
        t29Var.b = aq5.p(2, 1, 5);
        b = new px9(t29Var);
    }

    public px9(t29 t29Var) {
        this.a = (aq5) t29Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof px9) && this.a.equals(((px9) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
