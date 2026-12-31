// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dv7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public iv7 g;
    public int h;
    public boolean i;

    public static dv7 b(int i, String str, boolean z) {
        dv7 dv7Var = new dv7(1, true);
        dv7Var.c = i;
        dv7Var.e = str;
        dv7Var.i = z;
        return dv7Var;
    }

    public static dv7 c(int i, String str, String str2) {
        dv7 dv7Var = new dv7(5, true);
        dv7Var.c = i;
        dv7Var.e = str;
        dv7Var.f = str2;
        return dv7Var;
    }

    public static dv7 d(int i, String str) {
        dv7 dv7Var = new dv7(4, true);
        dv7Var.c = i;
        dv7Var.e = str;
        return dv7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (dv7.class != naVar.getClass()) {
            return false;
        }
        dv7 dv7Var = (dv7) naVar;
        return this.c == dv7Var.c && this.d == dv7Var.d && this.h == dv7Var.h && this.i == dv7Var.i && Objects.equals(this.e, dv7Var.e) && Objects.equals(this.f, dv7Var.f) && this.g == dv7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dv7.class != obj.getClass()) {
            return false;
        }
        dv7 dv7Var = (dv7) obj;
        if (this.c != dv7Var.c || this.h != dv7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != dv7Var.d || !Objects.equals(this.e, dv7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, dv7Var.f)) {
                return false;
            }
        }
        return this.g == dv7Var.g;
    }
}
