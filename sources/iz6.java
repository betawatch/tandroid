// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iz6 {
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
    public final fz6 c;
    public final zy6 d;
    public final List e;
    public final String f;
    public final bv5 g;
    public final long h;

    static {
        String str = smc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public iz6(Uri uri, String str, fz6 fz6Var, zy6 zy6Var, List list, String str2, bv5 bv5Var, long j2) {
        this.a = uri;
        this.b = wm7.n(str);
        this.c = fz6Var;
        this.d = zy6Var;
        this.e = list;
        this.f = str2;
        this.g = bv5Var;
        yu5 p2 = bv5.p();
        for (int i2 = 0; i2 < bv5Var.size(); i2++) {
            mz6 mz6Var = (mz6) bv5Var.get(i2);
            lz6 lz6Var = new lz6();
            lz6Var.a = mz6Var.a;
            lz6Var.b = mz6Var.b;
            lz6Var.c = mz6Var.c;
            lz6Var.d = mz6Var.d;
            lz6Var.e = mz6Var.e;
            lz6Var.f = mz6Var.f;
            lz6Var.g = mz6Var.g;
            p2.c(new kz6(lz6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz6)) {
            return false;
        }
        iz6 iz6Var = (iz6) obj;
        return this.a.equals(iz6Var.a) && Objects.equals(this.b, iz6Var.b) && Objects.equals(this.c, iz6Var.c) && Objects.equals(this.d, iz6Var.d) && this.e.equals(iz6Var.e) && Objects.equals(this.f, iz6Var.f) && this.g.equals(iz6Var.g) && this.h == iz6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        fz6 fz6Var = this.c;
        int hashCode3 = (hashCode2 + (fz6Var == null ? 0 : fz6Var.hashCode())) * 31;
        zy6 zy6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (zy6Var == null ? 0 : zy6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
