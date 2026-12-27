// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class se4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final kq2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final pe4 p;
    public final up9 q;

    /* JADX WARN: Multi-variable type inference failed */
    public se4(up9 up9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, kq2 kq2Var, int i5, int i6, int i7, String str3, String str4, int i8, pe4 pe4Var) {
        this.q = up9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = kq2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = pe4Var;
        a(str2, i8, up9Var, 1);
        a(str4, i8, up9Var, 2);
    }

    public static void a(String str, int i, up9 up9Var, int i2) {
        if (str == null || i == 1) {
            return;
        }
        char c = 0;
        uv4 listIterator = up9Var.listIterator(0);
        while (listIterator.hasNext()) {
            re4 re4Var = (re4) listIterator.next();
            if ((i2 == 1 ? re4Var.d : re4Var.e) == null) {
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
        if (!(obj instanceof se4)) {
            return false;
        }
        se4 se4Var = (se4) obj;
        return Objects.equals(this.q, se4Var.q) && this.a == se4Var.a && this.b == se4Var.b && this.c == se4Var.c && this.d == se4Var.d && this.e == se4Var.e && Objects.equals(this.f, se4Var.f) && Objects.equals(this.g, se4Var.g) && this.h == se4Var.h && Objects.equals(this.i, se4Var.i) && this.j == se4Var.j && this.k == se4Var.k && this.l == se4Var.l && Objects.equals(this.m, se4Var.m) && Objects.equals(this.n, se4Var.n) && this.o == se4Var.o && this.p == se4Var.p;
    }

    public final int hashCode() {
        return Objects.hashCode(this.p) + ((((Objects.hashCode(this.n) + ((Objects.hashCode(this.m) + ((((((((Objects.hashCode(this.i) + ((((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
