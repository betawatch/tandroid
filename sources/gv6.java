// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gv6 {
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
    public final dv6 c;
    public final xu6 d;
    public final List e;
    public final String f;
    public final sq5 g;
    public final long h;

    static {
        String str = egc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public gv6(Uri uri, String str, dv6 dv6Var, xu6 xu6Var, List list, String str2, sq5 sq5Var, long j2) {
        this.a = uri;
        this.b = oi7.n(str);
        this.c = dv6Var;
        this.d = xu6Var;
        this.e = list;
        this.f = str2;
        this.g = sq5Var;
        pq5 p2 = sq5.p();
        for (int i2 = 0; i2 < sq5Var.size(); i2++) {
            kv6 kv6Var = (kv6) sq5Var.get(i2);
            jv6 jv6Var = new jv6();
            jv6Var.a = kv6Var.a;
            jv6Var.b = kv6Var.b;
            jv6Var.c = kv6Var.c;
            jv6Var.d = kv6Var.d;
            jv6Var.e = kv6Var.e;
            jv6Var.f = kv6Var.f;
            jv6Var.g = kv6Var.g;
            p2.c(new iv6(jv6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv6)) {
            return false;
        }
        gv6 gv6Var = (gv6) obj;
        return this.a.equals(gv6Var.a) && Objects.equals(this.b, gv6Var.b) && Objects.equals(this.c, gv6Var.c) && Objects.equals(this.d, gv6Var.d) && this.e.equals(gv6Var.e) && Objects.equals(this.f, gv6Var.f) && this.g.equals(gv6Var.g) && this.h == gv6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        dv6 dv6Var = this.c;
        int hashCode3 = (hashCode2 + (dv6Var == null ? 0 : dv6Var.hashCode())) * 31;
        xu6 xu6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (xu6Var == null ? 0 : xu6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
