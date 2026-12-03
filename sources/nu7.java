// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nu7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public su7 g;
    public int h;
    public boolean i;

    public static nu7 b(int i, String str, boolean z) {
        nu7 nu7Var = new nu7(1, true);
        nu7Var.c = i;
        nu7Var.e = str;
        nu7Var.i = z;
        return nu7Var;
    }

    public static nu7 c(int i, String str, String str2) {
        nu7 nu7Var = new nu7(5, true);
        nu7Var.c = i;
        nu7Var.e = str;
        nu7Var.f = str2;
        return nu7Var;
    }

    public static nu7 d(int i, String str) {
        nu7 nu7Var = new nu7(4, true);
        nu7Var.c = i;
        nu7Var.e = str;
        return nu7Var;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this == kaVar) {
            return true;
        }
        if (nu7.class != kaVar.getClass()) {
            return false;
        }
        nu7 nu7Var = (nu7) kaVar;
        return this.c == nu7Var.c && this.d == nu7Var.d && this.h == nu7Var.h && this.i == nu7Var.i && Objects.equals(this.e, nu7Var.e) && Objects.equals(this.f, nu7Var.f) && this.g == nu7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nu7.class != obj.getClass()) {
            return false;
        }
        nu7 nu7Var = (nu7) obj;
        if (this.c != nu7Var.c || this.h != nu7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != nu7Var.d || !Objects.equals(this.e, nu7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, nu7Var.f)) {
                return false;
            }
        }
        return this.g == nu7Var.g;
    }
}
