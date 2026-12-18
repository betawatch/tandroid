// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b48 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public g48 g;
    public int h;
    public boolean i;

    public static b48 b(int i, String str, boolean z) {
        b48 b48Var = new b48(1, true);
        b48Var.c = i;
        b48Var.e = str;
        b48Var.i = z;
        return b48Var;
    }

    public static b48 c(int i, String str, String str2) {
        b48 b48Var = new b48(5, true);
        b48Var.c = i;
        b48Var.e = str;
        b48Var.f = str2;
        return b48Var;
    }

    public static b48 d(int i, String str) {
        b48 b48Var = new b48(4, true);
        b48Var.c = i;
        b48Var.e = str;
        return b48Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (b48.class != naVar.getClass()) {
            return false;
        }
        b48 b48Var = (b48) naVar;
        return this.c == b48Var.c && this.d == b48Var.d && this.h == b48Var.h && this.i == b48Var.i && Objects.equals(this.e, b48Var.e) && Objects.equals(this.f, b48Var.f) && this.g == b48Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b48.class != obj.getClass()) {
            return false;
        }
        b48 b48Var = (b48) obj;
        if (this.c != b48Var.c || this.h != b48Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != b48Var.d || !Objects.equals(this.e, b48Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, b48Var.f)) {
                return false;
            }
        }
        return this.g == b48Var.g;
    }
}
