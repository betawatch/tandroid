// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oi5 {
    public final ip4 a;
    public final String b;
    public final String c;

    public oi5(ip4 ip4Var, String str, String str2) {
        hp4 a = ip4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ip4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi5)) {
            return false;
        }
        oi5 oi5Var = (oi5) obj;
        return this.a.equals(oi5Var.a) && Objects.equals(this.b, oi5Var.b) && Objects.equals(this.c, oi5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
