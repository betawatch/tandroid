// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cj5 {
    public final wo4 a;
    public final String b;
    public final String c;

    public cj5(wo4 wo4Var, String str, String str2) {
        vo4 a = wo4Var.a();
        a.a = null;
        a.l = null;
        this.a = new wo4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj5)) {
            return false;
        }
        cj5 cj5Var = (cj5) obj;
        return this.a.equals(cj5Var.a) && Objects.equals(this.b, cj5Var.b) && Objects.equals(this.c, cj5Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
