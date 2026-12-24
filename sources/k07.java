// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k07 {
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
    public final h07 c;
    public final b07 d;
    public final List e;
    public final String f;
    public final lv5 g;
    public final long h;

    static {
        String str = spc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public k07(Uri uri, String str, h07 h07Var, b07 b07Var, List list, String str2, lv5 lv5Var, long j2) {
        this.a = uri;
        this.b = yn7.n(str);
        this.c = h07Var;
        this.d = b07Var;
        this.e = list;
        this.f = str2;
        this.g = lv5Var;
        iv5 p2 = lv5.p();
        for (int i2 = 0; i2 < lv5Var.size(); i2++) {
            o07 o07Var = (o07) lv5Var.get(i2);
            n07 n07Var = new n07();
            n07Var.a = o07Var.a;
            n07Var.b = o07Var.b;
            n07Var.c = o07Var.c;
            n07Var.d = o07Var.d;
            n07Var.e = o07Var.e;
            n07Var.f = o07Var.f;
            n07Var.g = o07Var.g;
            p2.c(new m07(n07Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k07)) {
            return false;
        }
        k07 k07Var = (k07) obj;
        return this.a.equals(k07Var.a) && Objects.equals(this.b, k07Var.b) && Objects.equals(this.c, k07Var.c) && Objects.equals(this.d, k07Var.d) && this.e.equals(k07Var.e) && Objects.equals(this.f, k07Var.f) && this.g.equals(k07Var.g) && this.h == k07Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        h07 h07Var = this.c;
        int hashCode3 = (hashCode2 + (h07Var == null ? 0 : h07Var.hashCode())) * 31;
        b07 b07Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (b07Var == null ? 0 : b07Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
