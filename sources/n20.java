// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n20 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final h10 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public n20(m20 m20Var) {
        this.a = m20Var.a;
        this.b = m20Var.b;
        this.c = m20Var.c;
        this.d = m20Var.d;
        this.e = m20Var.e;
        this.f = m20Var.f;
        this.g = m20Var.g;
        this.h = m20Var.h;
        this.i = m20Var.i;
        this.j = m20Var.j;
        this.k = m20Var.k;
    }

    public final m20 a() {
        m20 m20Var = new m20();
        m20Var.a = this.a;
        m20Var.b = this.b;
        m20Var.c = this.c;
        m20Var.d = this.d;
        m20Var.e = this.e;
        m20Var.f = this.f;
        m20Var.g = this.g;
        m20Var.h = this.h;
        m20Var.i = this.i;
        m20Var.j = this.j;
        m20Var.k = this.k;
        return m20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n20.class != obj.getClass()) {
            return false;
        }
        n20 n20Var = (n20) obj;
        return this.a == n20Var.a && this.b == n20Var.b && this.c == n20Var.c && this.d == n20Var.d && this.e == n20Var.e && this.f == n20Var.f && this.h == n20Var.h && this.i == n20Var.i && this.j == n20Var.j && this.k == n20Var.k && this.g.equals(n20Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
