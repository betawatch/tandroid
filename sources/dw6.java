// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dw6 {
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
    public final aw6 c;
    public final uv6 d;
    public final List e;
    public final String f;
    public final or5 g;
    public final long h;

    static {
        String str = mhc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public dw6(Uri uri, String str, aw6 aw6Var, uv6 uv6Var, List list, String str2, or5 or5Var, long j2) {
        this.a = uri;
        this.b = pj7.n(str);
        this.c = aw6Var;
        this.d = uv6Var;
        this.e = list;
        this.f = str2;
        this.g = or5Var;
        lr5 p2 = or5.p();
        for (int i2 = 0; i2 < or5Var.size(); i2++) {
            hw6 hw6Var = (hw6) or5Var.get(i2);
            gw6 gw6Var = new gw6();
            gw6Var.a = hw6Var.a;
            gw6Var.b = hw6Var.b;
            gw6Var.c = hw6Var.c;
            gw6Var.d = hw6Var.d;
            gw6Var.e = hw6Var.e;
            gw6Var.f = hw6Var.f;
            gw6Var.g = hw6Var.g;
            p2.c(new fw6(gw6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw6)) {
            return false;
        }
        dw6 dw6Var = (dw6) obj;
        return this.a.equals(dw6Var.a) && Objects.equals(this.b, dw6Var.b) && Objects.equals(this.c, dw6Var.c) && Objects.equals(this.d, dw6Var.d) && this.e.equals(dw6Var.e) && Objects.equals(this.f, dw6Var.f) && this.g.equals(dw6Var.g) && this.h == dw6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        aw6 aw6Var = this.c;
        int hashCode3 = (hashCode2 + (aw6Var == null ? 0 : aw6Var.hashCode())) * 31;
        uv6 uv6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (uv6Var == null ? 0 : uv6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
