// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fb4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final xn2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final cb4 p;
    public final gj9 q;

    /* JADX WARN: Multi-variable type inference failed */
    public fb4(gj9 gj9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, xn2 xn2Var, int i5, int i6, int i7, String str3, String str4, int i8, cb4 cb4Var) {
        this.q = gj9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = xn2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = cb4Var;
        a(str2, i8, gj9Var, 1);
        a(str4, i8, gj9Var, 2);
    }

    public static void a(String str, int i, gj9 gj9Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        yr4 listIterator = gj9Var.listIterator(0);
        while (listIterator.hasNext()) {
            eb4 eb4Var = (eb4) listIterator.next();
            if ((i2 == 1 ? eb4Var.d : eb4Var.e) == null) {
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
        if (!(obj instanceof fb4)) {
            return false;
        }
        fb4 fb4Var = (fb4) obj;
        return Objects.equals(this.q, fb4Var.q) && this.a == fb4Var.a && this.b == fb4Var.b && this.c == fb4Var.c && this.d == fb4Var.d && this.e == fb4Var.e && Objects.equals(this.f, fb4Var.f) && Objects.equals(this.g, fb4Var.g) && this.h == fb4Var.h && Objects.equals(this.i, fb4Var.i) && this.j == fb4Var.j && this.k == fb4Var.k && this.l == fb4Var.l && Objects.equals(this.m, fb4Var.m) && Objects.equals(this.n, fb4Var.n) && this.o == fb4Var.o && this.p == fb4Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
