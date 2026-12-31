// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class al5 {
    public final qq4 a;
    public final String b;
    public final String c;

    public al5(qq4 qq4Var, String str, String str2) {
        pq4 a = qq4Var.a();
        a.a = null;
        a.l = null;
        this.a = new qq4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al5)) {
            return false;
        }
        al5 al5Var = (al5) obj;
        return this.a.equals(al5Var.a) && Objects.equals(this.b, al5Var.b) && Objects.equals(this.c, al5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
