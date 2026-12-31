// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final i10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public o20(n20 n20Var) {
        this.a = n20Var.a;
        this.b = n20Var.b;
        this.c = n20Var.c;
        this.d = n20Var.d;
        this.e = n20Var.e;
        this.f = n20Var.f;
        this.g = n20Var.g;
        this.h = n20Var.h;
        this.i = n20Var.i;
        this.j = n20Var.j;
        this.k = n20Var.k;
    }

    public final n20 a() {
        n20 n20Var = new n20();
        n20Var.a = this.a;
        n20Var.b = this.b;
        n20Var.c = this.c;
        n20Var.d = this.d;
        n20Var.e = this.e;
        n20Var.f = this.f;
        n20Var.g = this.g;
        n20Var.h = this.h;
        n20Var.i = this.i;
        n20Var.j = this.j;
        n20Var.k = this.k;
        return n20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o20.class != obj.getClass()) {
            return false;
        }
        o20 o20Var = (o20) obj;
        return this.a == o20Var.a && this.b == o20Var.b && this.c == o20Var.c && this.d == o20Var.d && this.e == o20Var.e && this.f == o20Var.f && this.h == o20Var.h && this.i == o20Var.i && this.j == o20Var.j && this.k == o20Var.k && this.g.equals(o20Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
