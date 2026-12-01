// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ew6 {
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
    public final bw6 c;
    public final vv6 d;
    public final List e;
    public final String f;
    public final pr5 g;
    public final long h;

    static {
        String str = jhc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ew6(Uri uri, String str, bw6 bw6Var, vv6 vv6Var, List list, String str2, pr5 pr5Var, long j2) {
        this.a = uri;
        this.b = pj7.n(str);
        this.c = bw6Var;
        this.d = vv6Var;
        this.e = list;
        this.f = str2;
        this.g = pr5Var;
        mr5 p2 = pr5.p();
        for (int i2 = 0; i2 < pr5Var.size(); i2++) {
            iw6 iw6Var = (iw6) pr5Var.get(i2);
            hw6 hw6Var = new hw6();
            hw6Var.a = iw6Var.a;
            hw6Var.b = iw6Var.b;
            hw6Var.c = iw6Var.c;
            hw6Var.d = iw6Var.d;
            hw6Var.e = iw6Var.e;
            hw6Var.f = iw6Var.f;
            hw6Var.g = iw6Var.g;
            p2.c(new gw6(hw6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ew6)) {
            return false;
        }
        ew6 ew6Var = (ew6) obj;
        return this.a.equals(ew6Var.a) && Objects.equals(this.b, ew6Var.b) && Objects.equals(this.c, ew6Var.c) && Objects.equals(this.d, ew6Var.d) && this.e.equals(ew6Var.e) && Objects.equals(this.f, ew6Var.f) && this.g.equals(ew6Var.g) && this.h == ew6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        bw6 bw6Var = this.c;
        int hashCode3 = (hashCode2 + (bw6Var == null ? 0 : bw6Var.hashCode())) * 31;
        vv6 vv6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (vv6Var == null ? 0 : vv6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
