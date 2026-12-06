// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final t00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public v10(u10 u10Var) {
        this.a = u10Var.a;
        this.b = u10Var.b;
        this.c = u10Var.c;
        this.d = u10Var.d;
        this.e = u10Var.e;
        this.f = u10Var.f;
        this.g = u10Var.g;
        this.h = u10Var.h;
        this.i = u10Var.i;
        this.j = u10Var.j;
        this.k = u10Var.k;
    }

    public final u10 a() {
        u10 u10Var = new u10();
        u10Var.a = this.a;
        u10Var.b = this.b;
        u10Var.c = this.c;
        u10Var.d = this.d;
        u10Var.e = this.e;
        u10Var.f = this.f;
        u10Var.g = this.g;
        u10Var.h = this.h;
        u10Var.i = this.i;
        u10Var.j = this.j;
        u10Var.k = this.k;
        return u10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v10.class != obj.getClass()) {
            return false;
        }
        v10 v10Var = (v10) obj;
        return this.a == v10Var.a && this.b == v10Var.b && this.c == v10Var.c && this.d == v10Var.d && this.e == v10Var.e && this.f == v10Var.f && this.h == v10Var.h && this.i == v10Var.i && this.j == v10Var.j && this.k == v10Var.k && this.g.equals(v10Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
