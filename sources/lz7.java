// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lz7 extends la {
    public int c;
    public int d;
    public String e;
    public String f;
    public qz7 g;
    public int h;
    public boolean i;

    public static lz7 b(int i, String str, boolean z) {
        lz7 lz7Var = new lz7(1, true);
        lz7Var.c = i;
        lz7Var.e = str;
        lz7Var.i = z;
        return lz7Var;
    }

    public static lz7 c(int i, String str, String str2) {
        lz7 lz7Var = new lz7(5, true);
        lz7Var.c = i;
        lz7Var.e = str;
        lz7Var.f = str2;
        return lz7Var;
    }

    public static lz7 d(int i, String str) {
        lz7 lz7Var = new lz7(4, true);
        lz7Var.c = i;
        lz7Var.e = str;
        return lz7Var;
    }

    @Override // la
    public final boolean a(la laVar) {
        if (this == laVar) {
            return true;
        }
        if (lz7.class != laVar.getClass()) {
            return false;
        }
        lz7 lz7Var = (lz7) laVar;
        return this.c == lz7Var.c && this.d == lz7Var.d && this.h == lz7Var.h && this.i == lz7Var.i && Objects.equals(this.e, lz7Var.e) && Objects.equals(this.f, lz7Var.f) && this.g == lz7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lz7.class != obj.getClass()) {
            return false;
        }
        lz7 lz7Var = (lz7) obj;
        if (this.c != lz7Var.c || this.h != lz7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != lz7Var.d || !Objects.equals(this.e, lz7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, lz7Var.f)) {
                return false;
            }
        }
        return this.g == lz7Var.g;
    }
}
