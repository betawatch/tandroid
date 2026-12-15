// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cz6 {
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
    public final zy6 c;
    public final ty6 d;
    public final List e;
    public final String f;
    public final wu5 g;
    public final long h;

    static {
        String str = gmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public cz6(Uri uri, String str, zy6 zy6Var, ty6 ty6Var, List list, String str2, wu5 wu5Var, long j2) {
        this.a = uri;
        this.b = qm7.n(str);
        this.c = zy6Var;
        this.d = ty6Var;
        this.e = list;
        this.f = str2;
        this.g = wu5Var;
        tu5 p2 = wu5.p();
        for (int i2 = 0; i2 < wu5Var.size(); i2++) {
            gz6 gz6Var = (gz6) wu5Var.get(i2);
            fz6 fz6Var = new fz6();
            fz6Var.a = gz6Var.a;
            fz6Var.b = gz6Var.b;
            fz6Var.c = gz6Var.c;
            fz6Var.d = gz6Var.d;
            fz6Var.e = gz6Var.e;
            fz6Var.f = gz6Var.f;
            fz6Var.g = gz6Var.g;
            p2.c(new ez6(fz6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz6)) {
            return false;
        }
        cz6 cz6Var = (cz6) obj;
        return this.a.equals(cz6Var.a) && Objects.equals(this.b, cz6Var.b) && Objects.equals(this.c, cz6Var.c) && Objects.equals(this.d, cz6Var.d) && this.e.equals(cz6Var.e) && Objects.equals(this.f, cz6Var.f) && this.g.equals(cz6Var.g) && this.h == cz6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        zy6 zy6Var = this.c;
        int hashCode3 = (hashCode2 + (zy6Var == null ? 0 : zy6Var.hashCode())) * 31;
        ty6 ty6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (ty6Var == null ? 0 : ty6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
