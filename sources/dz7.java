// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dz7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public iz7 g;
    public int h;
    public boolean i;

    public static dz7 b(int i, String str, boolean z) {
        dz7 dz7Var = new dz7(1, true);
        dz7Var.c = i;
        dz7Var.e = str;
        dz7Var.i = z;
        return dz7Var;
    }

    public static dz7 c(int i, String str, String str2) {
        dz7 dz7Var = new dz7(5, true);
        dz7Var.c = i;
        dz7Var.e = str;
        dz7Var.f = str2;
        return dz7Var;
    }

    public static dz7 d(int i, String str) {
        dz7 dz7Var = new dz7(4, true);
        dz7Var.c = i;
        dz7Var.e = str;
        return dz7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (dz7.class != naVar.getClass()) {
            return false;
        }
        dz7 dz7Var = (dz7) naVar;
        return this.c == dz7Var.c && this.d == dz7Var.d && this.h == dz7Var.h && this.i == dz7Var.i && Objects.equals(this.e, dz7Var.e) && Objects.equals(this.f, dz7Var.f) && this.g == dz7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dz7.class != obj.getClass()) {
            return false;
        }
        dz7 dz7Var = (dz7) obj;
        if (this.c != dz7Var.c || this.h != dz7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != dz7Var.d || !Objects.equals(this.e, dz7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, dz7Var.f)) {
                return false;
            }
        }
        return this.g == dz7Var.g;
    }
}
