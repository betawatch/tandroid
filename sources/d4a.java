// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d4a {
    public static final d4a b;
    public final lv5 a;

    static {
        a09 a09Var = new a09((byte) 10);
        a09Var.b = lv5.p(2, 1, 5);
        b = new d4a(a09Var);
    }

    public d4a(a09 a09Var) {
        this.a = (lv5) a09Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d4a) && this.a.equals(((d4a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
