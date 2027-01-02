// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m74 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final nl2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final j74 p;
    public final da9 q;

    /* JADX WARN: Multi-variable type inference failed */
    public m74(da9 da9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, nl2 nl2Var, int i5, int i6, int i7, String str3, String str4, int i8, j74 j74Var) {
        this.q = da9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = nl2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = j74Var;
        a(str2, i8, da9Var, 1);
        a(str4, i8, da9Var, 2);
    }

    public static void a(String str, int i, da9 da9Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        sn4 listIterator = da9Var.listIterator(0);
        while (listIterator.hasNext()) {
            l74 l74Var = (l74) listIterator.next();
            if ((i2 == 1 ? l74Var.d : l74Var.e) == null) {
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
        if (!(obj instanceof m74)) {
            return false;
        }
        m74 m74Var = (m74) obj;
        return Objects.equals(this.q, m74Var.q) && this.a == m74Var.a && this.b == m74Var.b && this.c == m74Var.c && this.d == m74Var.d && this.e == m74Var.e && Objects.equals(this.f, m74Var.f) && Objects.equals(this.g, m74Var.g) && this.h == m74Var.h && Objects.equals(this.i, m74Var.i) && this.j == m74Var.j && this.k == m74Var.k && this.l == m74Var.l && Objects.equals(this.m, m74Var.m) && Objects.equals(this.n, m74Var.n) && this.o == m74Var.o && this.p == m74Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
