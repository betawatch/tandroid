// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class p10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final n00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public p10(o10 o10Var) {
        this.a = o10Var.a;
        this.b = o10Var.b;
        this.c = o10Var.c;
        this.d = o10Var.d;
        this.e = o10Var.e;
        this.f = o10Var.f;
        this.g = o10Var.g;
        this.h = o10Var.h;
        this.i = o10Var.i;
        this.j = o10Var.j;
        this.k = o10Var.k;
    }

    public final o10 a() {
        o10 o10Var = new o10();
        o10Var.a = this.a;
        o10Var.b = this.b;
        o10Var.c = this.c;
        o10Var.d = this.d;
        o10Var.e = this.e;
        o10Var.f = this.f;
        o10Var.g = this.g;
        o10Var.h = this.h;
        o10Var.i = this.i;
        o10Var.j = this.j;
        o10Var.k = this.k;
        return o10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p10.class != obj.getClass()) {
            return false;
        }
        p10 p10Var = (p10) obj;
        return this.a == p10Var.a && this.b == p10Var.b && this.c == p10Var.c && this.d == p10Var.d && this.e == p10Var.e && this.f == p10Var.f && this.h == p10Var.h && this.i == p10Var.i && this.j == p10Var.j && this.k == p10Var.k && this.g.equals(p10Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
