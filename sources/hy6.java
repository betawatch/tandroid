// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hy6 {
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
    public final ey6 c;
    public final yx6 d;
    public final List e;
    public final String f;
    public final bu5 g;
    public final long h;

    static {
        String str = nkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public hy6(Uri uri, String str, ey6 ey6Var, yx6 yx6Var, List list, String str2, bu5 bu5Var, long j2) {
        this.a = uri;
        this.b = tl7.n(str);
        this.c = ey6Var;
        this.d = yx6Var;
        this.e = list;
        this.f = str2;
        this.g = bu5Var;
        yt5 p2 = bu5.p();
        for (int i2 = 0; i2 < bu5Var.size(); i2++) {
            ly6 ly6Var = (ly6) bu5Var.get(i2);
            ky6 ky6Var = new ky6();
            ky6Var.a = ly6Var.a;
            ky6Var.b = ly6Var.b;
            ky6Var.c = ly6Var.c;
            ky6Var.d = ly6Var.d;
            ky6Var.e = ly6Var.e;
            ky6Var.f = ly6Var.f;
            ky6Var.g = ly6Var.g;
            p2.c(new jy6(ky6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy6)) {
            return false;
        }
        hy6 hy6Var = (hy6) obj;
        return this.a.equals(hy6Var.a) && Objects.equals(this.b, hy6Var.b) && Objects.equals(this.c, hy6Var.c) && Objects.equals(this.d, hy6Var.d) && this.e.equals(hy6Var.e) && Objects.equals(this.f, hy6Var.f) && this.g.equals(hy6Var.g) && this.h == hy6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        ey6 ey6Var = this.c;
        int hashCode3 = (hashCode2 + (ey6Var == null ? 0 : ey6Var.hashCode())) * 31;
        yx6 yx6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (yx6Var == null ? 0 : yx6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
