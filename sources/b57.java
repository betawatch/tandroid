// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b57 {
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
    public final y47 c;
    public final s47 d;
    public final List e;
    public final String f;
    public final uz5 g;
    public final long h;

    static {
        String str = ovc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public b57(Uri uri, String str, y47 y47Var, s47 s47Var, List list, String str2, uz5 uz5Var, long j2) {
        this.a = uri;
        this.b = ns7.n(str);
        this.c = y47Var;
        this.d = s47Var;
        this.e = list;
        this.f = str2;
        this.g = uz5Var;
        sz5 p2 = uz5.p();
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            f57 f57Var = (f57) uz5Var.get(i2);
            e57 e57Var = new e57();
            e57Var.a = f57Var.a;
            e57Var.b = f57Var.b;
            e57Var.c = f57Var.c;
            e57Var.d = f57Var.d;
            e57Var.e = f57Var.e;
            e57Var.f = f57Var.f;
            e57Var.g = f57Var.g;
            p2.c(new d57(e57Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b57)) {
            return false;
        }
        b57 b57Var = (b57) obj;
        return this.a.equals(b57Var.a) && Objects.equals(this.b, b57Var.b) && Objects.equals(this.c, b57Var.c) && Objects.equals(this.d, b57Var.d) && this.e.equals(b57Var.e) && Objects.equals(this.f, b57Var.f) && this.g.equals(b57Var.g) && this.h == b57Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        y47 y47Var = this.c;
        int hashCode3 = (hashCode2 + (y47Var == null ? 0 : y47Var.hashCode())) * 31;
        s47 s47Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (s47Var == null ? 0 : s47Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
