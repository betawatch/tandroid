// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q10 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final o00 g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public q10(p10 p10Var) {
        this.a = p10Var.a;
        this.b = p10Var.b;
        this.c = p10Var.c;
        this.d = p10Var.d;
        this.e = p10Var.e;
        this.f = p10Var.f;
        this.g = p10Var.g;
        this.h = p10Var.h;
        this.i = p10Var.i;
        this.j = p10Var.j;
        this.k = p10Var.k;
    }

    public final p10 a() {
        p10 p10Var = new p10();
        p10Var.a = this.a;
        p10Var.b = this.b;
        p10Var.c = this.c;
        p10Var.d = this.d;
        p10Var.e = this.e;
        p10Var.f = this.f;
        p10Var.g = this.g;
        p10Var.h = this.h;
        p10Var.i = this.i;
        p10Var.j = this.j;
        p10Var.k = this.k;
        return p10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q10.class != obj.getClass()) {
            return false;
        }
        q10 q10Var = (q10) obj;
        return this.a == q10Var.a && this.b == q10Var.b && this.c == q10Var.c && this.d == q10Var.d && this.e == q10Var.e && this.f == q10Var.f && this.h == q10Var.h && this.i == q10Var.i && this.j == q10Var.j && this.k == q10Var.k && this.g.equals(q10Var.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
