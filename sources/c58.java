// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public h58 g;
    public int h;
    public boolean i;

    public static c58 b(int i, String str, boolean z) {
        c58 c58Var = new c58(1, true);
        c58Var.c = i;
        c58Var.e = str;
        c58Var.i = z;
        return c58Var;
    }

    public static c58 c(int i, String str, String str2) {
        c58 c58Var = new c58(5, true);
        c58Var.c = i;
        c58Var.e = str;
        c58Var.f = str2;
        return c58Var;
    }

    public static c58 d(int i, String str) {
        c58 c58Var = new c58(4, true);
        c58Var.c = i;
        c58Var.e = str;
        return c58Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (c58.class != naVar.getClass()) {
            return false;
        }
        c58 c58Var = (c58) naVar;
        return this.c == c58Var.c && this.d == c58Var.d && this.h == c58Var.h && this.i == c58Var.i && Objects.equals(this.e, c58Var.e) && Objects.equals(this.f, c58Var.f) && this.g == c58Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c58.class != obj.getClass()) {
            return false;
        }
        c58 c58Var = (c58) obj;
        if (this.c != c58Var.c || this.h != c58Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != c58Var.d || !Objects.equals(this.e, c58Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, c58Var.f)) {
                return false;
            }
        }
        return this.g == c58Var.g;
    }
}
