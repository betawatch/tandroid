// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ix6 {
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
    public final fx6 c;
    public final zw6 d;
    public final List e;
    public final String f;
    public final rs5 g;
    public final long h;

    static {
        String str = wjc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ix6(Uri uri, String str, fx6 fx6Var, zw6 zw6Var, List list, String str2, rs5 rs5Var, long j2) {
        this.a = uri;
        this.b = uk7.n(str);
        this.c = fx6Var;
        this.d = zw6Var;
        this.e = list;
        this.f = str2;
        this.g = rs5Var;
        os5 p2 = rs5.p();
        for (int i2 = 0; i2 < rs5Var.size(); i2++) {
            mx6 mx6Var = (mx6) rs5Var.get(i2);
            lx6 lx6Var = new lx6();
            lx6Var.a = mx6Var.a;
            lx6Var.b = mx6Var.b;
            lx6Var.c = mx6Var.c;
            lx6Var.d = mx6Var.d;
            lx6Var.e = mx6Var.e;
            lx6Var.f = mx6Var.f;
            lx6Var.g = mx6Var.g;
            p2.c(new kx6(lx6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ix6)) {
            return false;
        }
        ix6 ix6Var = (ix6) obj;
        return this.a.equals(ix6Var.a) && Objects.equals(this.b, ix6Var.b) && Objects.equals(this.c, ix6Var.c) && Objects.equals(this.d, ix6Var.d) && this.e.equals(ix6Var.e) && Objects.equals(this.f, ix6Var.f) && this.g.equals(ix6Var.g) && this.h == ix6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        fx6 fx6Var = this.c;
        int hashCode3 = (hashCode2 + (fx6Var == null ? 0 : fx6Var.hashCode())) * 31;
        zw6 zw6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (zw6Var == null ? 0 : zw6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
