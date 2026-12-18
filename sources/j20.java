// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final e10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public j20(i20 i20Var) {
        this.a = i20Var.a;
        this.b = i20Var.b;
        this.c = i20Var.c;
        this.d = i20Var.d;
        this.e = i20Var.e;
        this.f = i20Var.f;
        this.g = i20Var.g;
        this.h = i20Var.h;
        this.i = i20Var.i;
        this.j = i20Var.j;
        this.k = i20Var.k;
    }

    public final i20 a() {
        i20 i20Var = new i20();
        i20Var.a = this.a;
        i20Var.b = this.b;
        i20Var.c = this.c;
        i20Var.d = this.d;
        i20Var.e = this.e;
        i20Var.f = this.f;
        i20Var.g = this.g;
        i20Var.h = this.h;
        i20Var.i = this.i;
        i20Var.j = this.j;
        i20Var.k = this.k;
        return i20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j20.class != obj.getClass()) {
            return false;
        }
        j20 j20Var = (j20) obj;
        return this.a == j20Var.a && this.b == j20Var.b && this.c == j20Var.c && this.d == j20Var.d && this.e == j20Var.e && this.f == j20Var.f && this.h == j20Var.h && this.i == j20Var.i && this.j == j20Var.j && this.k == j20Var.k && this.g.equals(j20Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
