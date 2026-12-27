// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class te4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final lq2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final qe4 p;
    public final tq9 q;

    /* JADX WARN: Multi-variable type inference failed */
    public te4(tq9 tq9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, lq2 lq2Var, int i5, int i6, int i7, String str3, String str4, int i8, qe4 qe4Var) {
        this.q = tq9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = lq2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = qe4Var;
        a(str2, i8, tq9Var, 1);
        a(str4, i8, tq9Var, 2);
    }

    public static void a(String str, int i, tq9 tq9Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        vv4 listIterator = tq9Var.listIterator(0);
        while (listIterator.hasNext()) {
            se4 se4Var = (se4) listIterator.next();
            if ((i2 == 1 ? se4Var.d : se4Var.e) == null) {
                if (c == 1) {
                    return;
                } else {
                    c = 2;
                }
            } else if (c == 2) {
                return;
            } else {
                c = 1;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te4)) {
            return false;
        }
        te4 te4Var = (te4) obj;
        return Objects.equals(this.q, te4Var.q) && this.a == te4Var.a && this.b == te4Var.b && this.c == te4Var.c && this.d == te4Var.d && this.e == te4Var.e && Objects.equals(this.f, te4Var.f) && Objects.equals(this.g, te4Var.g) && this.h == te4Var.h && Objects.equals(this.i, te4Var.i) && this.j == te4Var.j && this.k == te4Var.k && this.l == te4Var.l && Objects.equals(this.m, te4Var.m) && Objects.equals(this.n, te4Var.n) && this.o == te4Var.o && this.p == te4Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
