// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ux7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public zx7 g;
    public int h;
    public boolean i;

    public static ux7 b(int i, String str, boolean z) {
        ux7 ux7Var = new ux7(1, true);
        ux7Var.c = i;
        ux7Var.e = str;
        ux7Var.i = z;
        return ux7Var;
    }

    public static ux7 c(int i, String str, String str2) {
        ux7 ux7Var = new ux7(5, true);
        ux7Var.c = i;
        ux7Var.e = str;
        ux7Var.f = str2;
        return ux7Var;
    }

    public static ux7 d(int i, String str) {
        ux7 ux7Var = new ux7(4, true);
        ux7Var.c = i;
        ux7Var.e = str;
        return ux7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (ux7.class != naVar.getClass()) {
            return false;
        }
        ux7 ux7Var = (ux7) naVar;
        return this.c == ux7Var.c && this.d == ux7Var.d && this.h == ux7Var.h && this.i == ux7Var.i && Objects.equals(this.e, ux7Var.e) && Objects.equals(this.f, ux7Var.f) && this.g == ux7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ux7.class != obj.getClass()) {
            return false;
        }
        ux7 ux7Var = (ux7) obj;
        if (this.c != ux7Var.c || this.h != ux7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != ux7Var.d || !Objects.equals(this.e, ux7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, ux7Var.f)) {
                return false;
            }
        }
        return this.g == ux7Var.g;
    }
}
