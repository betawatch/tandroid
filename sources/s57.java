// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s57 {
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
    public final p57 c;
    public final j57 d;
    public final List e;
    public final String f;
    public final r06 g;
    public final long h;

    static {
        String str = ufe.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public s57(Uri uri, String str, p57 p57Var, j57 j57Var, List list, String str2, r06 r06Var, long j2) {
        this.a = uri;
        this.b = ht7.n(str);
        this.c = p57Var;
        this.d = j57Var;
        this.e = list;
        this.f = str2;
        this.g = r06Var;
        p06 p2 = r06.p();
        for (int i2 = 0; i2 < r06Var.size(); i2++) {
            w57 w57Var = (w57) r06Var.get(i2);
            v57 v57Var = new v57();
            v57Var.a = w57Var.a;
            v57Var.b = w57Var.b;
            v57Var.c = w57Var.c;
            v57Var.d = w57Var.d;
            v57Var.e = w57Var.e;
            v57Var.f = w57Var.f;
            v57Var.g = w57Var.g;
            p2.c(new u57(v57Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s57)) {
            return false;
        }
        s57 s57Var = (s57) obj;
        return this.a.equals(s57Var.a) && Objects.equals(this.b, s57Var.b) && Objects.equals(this.c, s57Var.c) && Objects.equals(this.d, s57Var.d) && this.e.equals(s57Var.e) && Objects.equals(this.f, s57Var.f) && this.g.equals(s57Var.g) && this.h == s57Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        p57 p57Var = this.c;
        int hashCode3 = (hashCode2 + (p57Var == null ? 0 : p57Var.hashCode())) * 31;
        j57 j57Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (j57Var == null ? 0 : j57Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
