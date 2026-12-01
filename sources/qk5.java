// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qk5 {
    public final kq4 a;
    public final String b;
    public final String c;

    public qk5(kq4 kq4Var, String str, String str2) {
        jq4 a = kq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new kq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk5)) {
            return false;
        }
        qk5 qk5Var = (qk5) obj;
        return this.a.equals(qk5Var.a) && Objects.equals(this.b, qk5Var.b) && Objects.equals(this.c, qk5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
