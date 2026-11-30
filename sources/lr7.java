// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lr7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public qr7 g;
    public int h;
    public boolean i;

    public static lr7 b(int i, String str, boolean z) {
        lr7 lr7Var = new lr7(1, true);
        lr7Var.c = i;
        lr7Var.e = str;
        lr7Var.i = z;
        return lr7Var;
    }

    public static lr7 c(int i, String str, String str2) {
        lr7 lr7Var = new lr7(5, true);
        lr7Var.c = i;
        lr7Var.e = str;
        lr7Var.f = str2;
        return lr7Var;
    }

    public static lr7 d(int i, String str) {
        lr7 lr7Var = new lr7(4, true);
        lr7Var.c = i;
        lr7Var.e = str;
        return lr7Var;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this == jaVar) {
            return true;
        }
        if (lr7.class != jaVar.getClass()) {
            return false;
        }
        lr7 lr7Var = (lr7) jaVar;
        return this.c == lr7Var.c && this.d == lr7Var.d && this.h == lr7Var.h && this.i == lr7Var.i && Objects.equals(this.e, lr7Var.e) && Objects.equals(this.f, lr7Var.f) && this.g == lr7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lr7.class != obj.getClass()) {
            return false;
        }
        lr7 lr7Var = (lr7) obj;
        if (this.c != lr7Var.c || this.h != lr7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != lr7Var.d || !Objects.equals(this.e, lr7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, lr7Var.f)) {
                return false;
            }
        }
        return this.g == lr7Var.g;
    }
}
