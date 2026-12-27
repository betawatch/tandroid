// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g67 {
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
    public final d67 c;
    public final x57 d;
    public final List e;
    public final String f;
    public final t06 g;
    public final long h;

    static {
        String str = ghe.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public g67(Uri uri, String str, d67 d67Var, x57 x57Var, List list, String str2, t06 t06Var, long j2) {
        this.a = uri;
        this.b = vt7.n(str);
        this.c = d67Var;
        this.d = x57Var;
        this.e = list;
        this.f = str2;
        this.g = t06Var;
        r06 p2 = t06.p();
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            k67 k67Var = (k67) t06Var.get(i2);
            j67 j67Var = new j67();
            j67Var.a = k67Var.a;
            j67Var.b = k67Var.b;
            j67Var.c = k67Var.c;
            j67Var.d = k67Var.d;
            j67Var.e = k67Var.e;
            j67Var.f = k67Var.f;
            j67Var.g = k67Var.g;
            p2.c(new i67(j67Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g67)) {
            return false;
        }
        g67 g67Var = (g67) obj;
        return this.a.equals(g67Var.a) && Objects.equals(this.b, g67Var.b) && Objects.equals(this.c, g67Var.c) && Objects.equals(this.d, g67Var.d) && this.e.equals(g67Var.e) && Objects.equals(this.f, g67Var.f) && this.g.equals(g67Var.g) && this.h == g67Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        d67 d67Var = this.c;
        int hashCode3 = (hashCode2 + (d67Var == null ? 0 : d67Var.hashCode())) * 31;
        x57 x57Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (x57Var == null ? 0 : x57Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
