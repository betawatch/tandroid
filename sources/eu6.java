// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eu6 {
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
    public final bu6 c;
    public final vt6 d;
    public final List e;
    public final String f;
    public final op5 g;
    public final long h;

    static {
        String str = xec.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public eu6(Uri uri, String str, bu6 bu6Var, vt6 vt6Var, List list, String str2, op5 op5Var, long j2) {
        this.a = uri;
        this.b = lh7.n(str);
        this.c = bu6Var;
        this.d = vt6Var;
        this.e = list;
        this.f = str2;
        this.g = op5Var;
        lp5 p2 = op5.p();
        for (int i2 = 0; i2 < op5Var.size(); i2++) {
            iu6 iu6Var = (iu6) op5Var.get(i2);
            hu6 hu6Var = new hu6();
            hu6Var.a = iu6Var.a;
            hu6Var.b = iu6Var.b;
            hu6Var.c = iu6Var.c;
            hu6Var.d = iu6Var.d;
            hu6Var.e = iu6Var.e;
            hu6Var.f = iu6Var.f;
            hu6Var.g = iu6Var.g;
            p2.c(new gu6(hu6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu6)) {
            return false;
        }
        eu6 eu6Var = (eu6) obj;
        return this.a.equals(eu6Var.a) && Objects.equals(this.b, eu6Var.b) && Objects.equals(this.c, eu6Var.c) && Objects.equals(this.d, eu6Var.d) && this.e.equals(eu6Var.e) && Objects.equals(this.f, eu6Var.f) && this.g.equals(eu6Var.g) && this.h == eu6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        bu6 bu6Var = this.c;
        int hashCode3 = (hashCode2 + (bu6Var == null ? 0 : bu6Var.hashCode())) * 31;
        vt6 vt6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (vt6Var == null ? 0 : vt6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
