// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ty6 {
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
    public final qy6 c;
    public final ky6 d;
    public final List e;
    public final String f;
    public final cu5 g;
    public final long h;

    static {
        String str = wkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ty6(Uri uri, String str, qy6 qy6Var, ky6 ky6Var, List list, String str2, cu5 cu5Var, long j2) {
        this.a = uri;
        this.b = gm7.n(str);
        this.c = qy6Var;
        this.d = ky6Var;
        this.e = list;
        this.f = str2;
        this.g = cu5Var;
        zt5 p2 = cu5.p();
        for (int i2 = 0; i2 < cu5Var.size(); i2++) {
            xy6 xy6Var = (xy6) cu5Var.get(i2);
            wy6 wy6Var = new wy6();
            wy6Var.a = xy6Var.a;
            wy6Var.b = xy6Var.b;
            wy6Var.c = xy6Var.c;
            wy6Var.d = xy6Var.d;
            wy6Var.e = xy6Var.e;
            wy6Var.f = xy6Var.f;
            wy6Var.g = xy6Var.g;
            p2.c(new vy6(wy6Var));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty6)) {
            return false;
        }
        ty6 ty6Var = (ty6) obj;
        return this.a.equals(ty6Var.a) && Objects.equals(this.b, ty6Var.b) && Objects.equals(this.c, ty6Var.c) && Objects.equals(this.d, ty6Var.d) && this.e.equals(ty6Var.e) && Objects.equals(this.f, ty6Var.f) && this.g.equals(ty6Var.g) && this.h == ty6Var.h;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        qy6 qy6Var = this.c;
        int hashCode3 = (hashCode2 + (qy6Var == null ? 0 : qy6Var.hashCode())) * 31;
        ky6 ky6Var = this.d;
        int hashCode4 = (this.e.hashCode() + ((hashCode3 + (ky6Var == null ? 0 : ky6Var.hashCode())) * 31)) * 31;
        return (int) (((this.g.hashCode() + ((hashCode4 + (this.f != null ? r0.hashCode() : 0)) * 31)) * 31 * 31) + this.h);
    }
}
