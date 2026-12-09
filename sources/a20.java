// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final y00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public a20(z10 z10Var) {
        this.a = z10Var.a;
        this.b = z10Var.b;
        this.c = z10Var.c;
        this.d = z10Var.d;
        this.e = z10Var.e;
        this.f = z10Var.f;
        this.g = z10Var.g;
        this.h = z10Var.h;
        this.i = z10Var.i;
        this.j = z10Var.j;
        this.k = z10Var.k;
    }

    public final z10 a() {
        z10 z10Var = new z10();
        z10Var.a = this.a;
        z10Var.b = this.b;
        z10Var.c = this.c;
        z10Var.d = this.d;
        z10Var.e = this.e;
        z10Var.f = this.f;
        z10Var.g = this.g;
        z10Var.h = this.h;
        z10Var.i = this.i;
        z10Var.j = this.j;
        z10Var.k = this.k;
        return z10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a20.class != obj.getClass()) {
            return false;
        }
        a20 a20Var = (a20) obj;
        return this.a == a20Var.a && this.b == a20Var.b && this.c == a20Var.c && this.d == a20Var.d && this.e == a20Var.e && this.f == a20Var.f && this.h == a20Var.h && this.i == a20Var.i && this.j == a20Var.j && this.k == a20Var.k && this.g.equals(a20Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
