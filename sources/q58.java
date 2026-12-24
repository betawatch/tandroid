// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public v58 g;
    public int h;
    public boolean i;

    public static q58 b(int i, String str, boolean z) {
        q58 q58Var = new q58(1, true);
        q58Var.c = i;
        q58Var.e = str;
        q58Var.i = z;
        return q58Var;
    }

    public static q58 c(int i, String str, String str2) {
        q58 q58Var = new q58(5, true);
        q58Var.c = i;
        q58Var.e = str;
        q58Var.f = str2;
        return q58Var;
    }

    public static q58 d(int i, String str) {
        q58 q58Var = new q58(4, true);
        q58Var.c = i;
        q58Var.e = str;
        return q58Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (q58.class != naVar.getClass()) {
            return false;
        }
        q58 q58Var = (q58) naVar;
        return this.c == q58Var.c && this.d == q58Var.d && this.h == q58Var.h && this.i == q58Var.i && Objects.equals(this.e, q58Var.e) && Objects.equals(this.f, q58Var.f) && this.g == q58Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q58.class != obj.getClass()) {
            return false;
        }
        q58 q58Var = (q58) obj;
        if (this.c != q58Var.c || this.h != q58Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != q58Var.d || !Objects.equals(this.e, q58Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, q58Var.f)) {
                return false;
            }
        }
        return this.g == q58Var.g;
    }
}
