// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ku6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final hu6 c;
    public final bu6 d;
    public final List e;
    public final String f;
    public final xp5 g;
    public final long h;

    static {
        String str = ojf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ku6(Uri uri, String str, hu6 hu6Var, bu6 bu6Var, List list, String str2, xp5 xp5Var, long j2) {
        this.a = uri;
        this.b = ch7.n(str);
        this.c = hu6Var;
        this.d = bu6Var;
        this.e = list;
        this.f = str2;
        this.g = xp5Var;
        vp5 p2 = xp5.p();
        for (int i2 = 0; i2 < xp5Var.size(); i2++) {
            ou6 ou6Var = (ou6) xp5Var.get(i2);
            rb2 rb2Var = new rb2();
            rb2Var.d = ou6Var.a;
            rb2Var.a = ou6Var.b;
            rb2Var.e = ou6Var.c;
            rb2Var.b = ou6Var.d;
            rb2Var.c = ou6Var.e;
            rb2Var.f = ou6Var.f;
            rb2Var.h = ou6Var.g;
            p2.c(new nu6(rb2Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku6)) {
            return false;
        }
        ku6 ku6Var = (ku6) obj;
        return this.a.equals(ku6Var.a) && Objects.equals(this.b, ku6Var.b) && Objects.equals(this.c, ku6Var.c) && Objects.equals(this.d, ku6Var.d) && this.e.equals(ku6Var.e) && Objects.equals(this.f, ku6Var.f) && this.g.equals(ku6Var.g) && this.h == ku6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        hu6 hu6Var = this.c;
        int hashCode3 = (hashCode2 + (hu6Var == null ? 0 : hu6Var.hashCode())) * 31;
        bu6 bu6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (bu6Var == null ? 0 : bu6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
