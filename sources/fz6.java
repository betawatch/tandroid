// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fz6 {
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
    public final cz6 c;
    public final wy6 d;
    public final List e;
    public final String f;
    public final yu5 g;
    public final long h;

    static {
        String str = nmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public fz6(Uri uri, String str, cz6 cz6Var, wy6 wy6Var, List list, String str2, yu5 yu5Var, long j2) {
        this.a = uri;
        this.b = tm7.n(str);
        this.c = cz6Var;
        this.d = wy6Var;
        this.e = list;
        this.f = str2;
        this.g = yu5Var;
        vu5 p2 = yu5.p();
        for (int i2 = 0; i2 < yu5Var.size(); i2++) {
            jz6 jz6Var = (jz6) yu5Var.get(i2);
            iz6 iz6Var = new iz6();
            iz6Var.a = jz6Var.a;
            iz6Var.b = jz6Var.b;
            iz6Var.c = jz6Var.c;
            iz6Var.d = jz6Var.d;
            iz6Var.e = jz6Var.e;
            iz6Var.f = jz6Var.f;
            iz6Var.g = jz6Var.g;
            p2.c(new hz6(iz6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz6)) {
            return false;
        }
        fz6 fz6Var = (fz6) obj;
        return this.a.equals(fz6Var.a) && Objects.equals(this.b, fz6Var.b) && Objects.equals(this.c, fz6Var.c) && Objects.equals(this.d, fz6Var.d) && this.e.equals(fz6Var.e) && Objects.equals(this.f, fz6Var.f) && this.g.equals(fz6Var.g) && this.h == fz6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        cz6 cz6Var = this.c;
        int hashCode3 = (hashCode2 + (cz6Var == null ? 0 : cz6Var.hashCode())) * 31;
        wy6 wy6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (wy6Var == null ? 0 : wy6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
