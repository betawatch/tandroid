// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p07 {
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
    public final m07 c;
    public final g07 d;
    public final List e;
    public final String f;
    public final fv5 g;
    public final long h;

    static {
        String str = lbf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public p07(Uri uri, String str, m07 m07Var, g07 g07Var, List list, String str2, fv5 fv5Var, long j2) {
        this.a = uri;
        this.b = xn7.n(str);
        this.c = m07Var;
        this.d = g07Var;
        this.e = list;
        this.f = str2;
        this.g = fv5Var;
        dv5 p2 = fv5.p();
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            t07 t07Var = (t07) fv5Var.get(i2);
            s07 s07Var = new s07();
            s07Var.a = t07Var.a;
            s07Var.b = t07Var.b;
            s07Var.c = t07Var.c;
            s07Var.d = t07Var.d;
            s07Var.e = t07Var.e;
            s07Var.f = t07Var.f;
            s07Var.g = t07Var.g;
            p2.c(new r07(s07Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p07)) {
            return false;
        }
        p07 p07Var = (p07) obj;
        return this.a.equals(p07Var.a) && Objects.equals(this.b, p07Var.b) && Objects.equals(this.c, p07Var.c) && Objects.equals(this.d, p07Var.d) && this.e.equals(p07Var.e) && Objects.equals(this.f, p07Var.f) && this.g.equals(p07Var.g) && this.h == p07Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        m07 m07Var = this.c;
        int hashCode3 = (hashCode2 + (m07Var == null ? 0 : m07Var.hashCode())) * 31;
        g07 g07Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (g07Var == null ? 0 : g07Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
