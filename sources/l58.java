// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l58 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public q58 g;
    public int h;
    public boolean i;

    public static l58 b(int i, String str, boolean z) {
        l58 l58Var = new l58(1, true);
        l58Var.c = i;
        l58Var.e = str;
        l58Var.i = z;
        return l58Var;
    }

    public static l58 c(int i, String str, String str2) {
        l58 l58Var = new l58(5, true);
        l58Var.c = i;
        l58Var.e = str;
        l58Var.f = str2;
        return l58Var;
    }

    public static l58 d(int i, String str) {
        l58 l58Var = new l58(4, true);
        l58Var.c = i;
        l58Var.e = str;
        return l58Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (l58.class != naVar.getClass()) {
            return false;
        }
        l58 l58Var = (l58) naVar;
        return this.c == l58Var.c && this.d == l58Var.d && this.h == l58Var.h && this.i == l58Var.i && Objects.equals(this.e, l58Var.e) && Objects.equals(this.f, l58Var.f) && this.g == l58Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l58.class != obj.getClass()) {
            return false;
        }
        l58 l58Var = (l58) obj;
        if (this.c != l58Var.c || this.h != l58Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != l58Var.d || !Objects.equals(this.e, l58Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, l58Var.f)) {
                return false;
            }
        }
        return this.g == l58Var.g;
    }
}
