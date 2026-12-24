// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n67 {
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
    public final k67 c;
    public final e67 d;
    public final List e;
    public final String f;
    public final b16 g;
    public final long h;

    static {
        String str = ayc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public n67(Uri uri, String str, k67 k67Var, e67 e67Var, List list, String str2, b16 b16Var, long j2) {
        this.a = uri;
        this.b = zt7.n(str);
        this.c = k67Var;
        this.d = e67Var;
        this.e = list;
        this.f = str2;
        this.g = b16Var;
        z06 p2 = b16.p();
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            r67 r67Var = (r67) b16Var.get(i2);
            q67 q67Var = new q67();
            q67Var.a = r67Var.a;
            q67Var.b = r67Var.b;
            q67Var.c = r67Var.c;
            q67Var.d = r67Var.d;
            q67Var.e = r67Var.e;
            q67Var.f = r67Var.f;
            q67Var.g = r67Var.g;
            p2.c(new p67(q67Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n67)) {
            return false;
        }
        n67 n67Var = (n67) obj;
        return this.a.equals(n67Var.a) && Objects.equals(this.b, n67Var.b) && Objects.equals(this.c, n67Var.c) && Objects.equals(this.d, n67Var.d) && this.e.equals(n67Var.e) && Objects.equals(this.f, n67Var.f) && this.g.equals(n67Var.g) && this.h == n67Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        k67 k67Var = this.c;
        int hashCode3 = (hashCode2 + (k67Var == null ? 0 : k67Var.hashCode())) * 31;
        e67 e67Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (e67Var == null ? 0 : e67Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
