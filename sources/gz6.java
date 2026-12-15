// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gz6 {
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
    public final dz6 c;
    public final xy6 d;
    public final List e;
    public final String f;
    public final zu5 g;
    public final long h;

    static {
        String str = pmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public gz6(Uri uri, String str, dz6 dz6Var, xy6 xy6Var, List list, String str2, zu5 zu5Var, long j2) {
        this.a = uri;
        this.b = um7.n(str);
        this.c = dz6Var;
        this.d = xy6Var;
        this.e = list;
        this.f = str2;
        this.g = zu5Var;
        wu5 p2 = zu5.p();
        for (int i2 = 0; i2 < zu5Var.size(); i2++) {
            kz6 kz6Var = (kz6) zu5Var.get(i2);
            jz6 jz6Var = new jz6();
            jz6Var.a = kz6Var.a;
            jz6Var.b = kz6Var.b;
            jz6Var.c = kz6Var.c;
            jz6Var.d = kz6Var.d;
            jz6Var.e = kz6Var.e;
            jz6Var.f = kz6Var.f;
            jz6Var.g = kz6Var.g;
            p2.c(new iz6(jz6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz6)) {
            return false;
        }
        gz6 gz6Var = (gz6) obj;
        return this.a.equals(gz6Var.a) && Objects.equals(this.b, gz6Var.b) && Objects.equals(this.c, gz6Var.c) && Objects.equals(this.d, gz6Var.d) && this.e.equals(gz6Var.e) && Objects.equals(this.f, gz6Var.f) && this.g.equals(gz6Var.g) && this.h == gz6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        dz6 dz6Var = this.c;
        int hashCode3 = (hashCode2 + (dz6Var == null ? 0 : dz6Var.hashCode())) * 31;
        xy6 xy6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (xy6Var == null ? 0 : xy6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
