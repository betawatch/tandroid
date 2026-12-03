// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ll5 {
    public final er4 a;
    public final String b;
    public final String c;

    public ll5(er4 er4Var, String str, String str2) {
        dr4 a = er4Var.a();
        a.a = null;
        a.l = null;
        this.a = new er4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll5)) {
            return false;
        }
        ll5 ll5Var = (ll5) obj;
        return this.a.equals(ll5Var.a) && Objects.equals(this.b, ll5Var.b) && Objects.equals(this.c, ll5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
