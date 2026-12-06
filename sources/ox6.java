// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ox6 {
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
    public final lx6 c;
    public final fx6 d;
    public final List e;
    public final String f;
    public final ys5 g;
    public final long h;

    static {
        String str = dkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ox6(Uri uri, String str, lx6 lx6Var, fx6 fx6Var, List list, String str2, ys5 ys5Var, long j2) {
        this.a = uri;
        this.b = al7.n(str);
        this.c = lx6Var;
        this.d = fx6Var;
        this.e = list;
        this.f = str2;
        this.g = ys5Var;
        vs5 p2 = ys5.p();
        for (int i2 = 0; i2 < ys5Var.size(); i2++) {
            sx6 sx6Var = (sx6) ys5Var.get(i2);
            rx6 rx6Var = new rx6();
            rx6Var.a = sx6Var.a;
            rx6Var.b = sx6Var.b;
            rx6Var.c = sx6Var.c;
            rx6Var.d = sx6Var.d;
            rx6Var.e = sx6Var.e;
            rx6Var.f = sx6Var.f;
            rx6Var.g = sx6Var.g;
            p2.c(new qx6(rx6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox6)) {
            return false;
        }
        ox6 ox6Var = (ox6) obj;
        return this.a.equals(ox6Var.a) && Objects.equals(this.b, ox6Var.b) && Objects.equals(this.c, ox6Var.c) && Objects.equals(this.d, ox6Var.d) && this.e.equals(ox6Var.e) && Objects.equals(this.f, ox6Var.f) && this.g.equals(ox6Var.g) && this.h == ox6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        lx6 lx6Var = this.c;
        int hashCode3 = (hashCode2 + (lx6Var == null ? 0 : lx6Var.hashCode())) * 31;
        fx6 fx6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (fx6Var == null ? 0 : fx6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
