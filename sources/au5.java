// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class au5 {
    public final ix4 a;
    public final String b;
    public final String c;

    public au5(ix4 ix4Var, String str, String str2) {
        hx4 a = ix4Var.a();
        a.a = null;
        a.l = null;
        this.a = new ix4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au5)) {
            return false;
        }
        au5 au5Var = (au5) obj;
        return this.a.equals(au5Var.a) && Objects.equals(this.b, au5Var.b) && Objects.equals(this.c, au5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
