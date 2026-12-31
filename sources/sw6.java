// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sw6 {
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
    public final pw6 c;
    public final jw6 d;
    public final List e;
    public final String f;
    public final vr5 g;
    public final long h;

    static {
        String str = pjf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public sw6(Uri uri, String str, pw6 pw6Var, jw6 jw6Var, List list, String str2, vr5 vr5Var, long j2) {
        this.a = uri;
        this.b = rj7.n(str);
        this.c = pw6Var;
        this.d = jw6Var;
        this.e = list;
        this.f = str2;
        this.g = vr5Var;
        tr5 p2 = vr5.p();
        for (int i2 = 0; i2 < vr5Var.size(); i2++) {
            vw6 vw6Var = (vw6) vr5Var.get(i2);
            lc2 lc2Var = new lc2();
            lc2Var.d = vw6Var.a;
            lc2Var.a = vw6Var.b;
            lc2Var.e = vw6Var.c;
            lc2Var.b = vw6Var.d;
            lc2Var.c = vw6Var.e;
            lc2Var.f = vw6Var.f;
            lc2Var.g = vw6Var.g;
            p2.c(new uw6(lc2Var));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw6)) {
            return false;
        }
        sw6 sw6Var = (sw6) obj;
        return this.a.equals(sw6Var.a) && Objects.equals(this.b, sw6Var.b) && Objects.equals(this.c, sw6Var.c) && Objects.equals(this.d, sw6Var.d) && this.e.equals(sw6Var.e) && Objects.equals(this.f, sw6Var.f) && this.g.equals(sw6Var.g) && this.h == sw6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        pw6 pw6Var = this.c;
        int hashCode3 = (hashCode2 + (pw6Var == null ? 0 : pw6Var.hashCode())) * 31;
        jw6 jw6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (jw6Var == null ? 0 : jw6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
