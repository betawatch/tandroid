// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k30 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final e20 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public k30(j30 j30Var) {
        this.a = j30Var.a;
        this.b = j30Var.b;
        this.c = j30Var.c;
        this.d = j30Var.d;
        this.e = j30Var.e;
        this.f = j30Var.f;
        this.g = j30Var.g;
        this.h = j30Var.h;
        this.i = j30Var.i;
        this.j = j30Var.j;
        this.k = j30Var.k;
    }

    public final j30 a() {
        j30 j30Var = new j30();
        j30Var.a = this.a;
        j30Var.b = this.b;
        j30Var.c = this.c;
        j30Var.d = this.d;
        j30Var.e = this.e;
        j30Var.f = this.f;
        j30Var.g = this.g;
        j30Var.h = this.h;
        j30Var.i = this.i;
        j30Var.j = this.j;
        j30Var.k = this.k;
        return j30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k30.class != obj.getClass()) {
            return false;
        }
        k30 k30Var = (k30) obj;
        return this.a == k30Var.a && this.b == k30Var.b && this.c == k30Var.c && this.d == k30Var.d && this.e == k30Var.e && this.f == k30Var.f && this.h == k30Var.h && this.i == k30Var.i && this.j == k30Var.j && this.k == k30Var.k && this.g.equals(k30Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
