// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i30 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final c20 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public i30(h30 h30Var) {
        this.a = h30Var.a;
        this.b = h30Var.b;
        this.c = h30Var.c;
        this.d = h30Var.d;
        this.e = h30Var.e;
        this.f = h30Var.f;
        this.g = h30Var.g;
        this.h = h30Var.h;
        this.i = h30Var.i;
        this.j = h30Var.j;
        this.k = h30Var.k;
    }

    public final h30 a() {
        h30 h30Var = new h30();
        h30Var.a = this.a;
        h30Var.b = this.b;
        h30Var.c = this.c;
        h30Var.d = this.d;
        h30Var.e = this.e;
        h30Var.f = this.f;
        h30Var.g = this.g;
        h30Var.h = this.h;
        h30Var.i = this.i;
        h30Var.j = this.j;
        h30Var.k = this.k;
        return h30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i30.class != obj.getClass()) {
            return false;
        }
        i30 i30Var = (i30) obj;
        return this.a == i30Var.a && this.b == i30Var.b && this.c == i30Var.c && this.d == i30Var.d && this.e == i30Var.e && this.f == i30Var.f && this.h == i30Var.h && this.i == i30Var.i && this.j == i30Var.j && this.k == i30Var.k && this.g.equals(i30Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
