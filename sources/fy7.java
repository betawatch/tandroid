// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fy7 extends la {
    public int c;
    public int d;
    public String e;
    public String f;
    public ky7 g;
    public int h;
    public boolean i;

    public static fy7 b(int i, String str, boolean z) {
        fy7 fy7Var = new fy7(1, true);
        fy7Var.c = i;
        fy7Var.e = str;
        fy7Var.i = z;
        return fy7Var;
    }

    public static fy7 c(int i, String str, String str2) {
        fy7 fy7Var = new fy7(5, true);
        fy7Var.c = i;
        fy7Var.e = str;
        fy7Var.f = str2;
        return fy7Var;
    }

    public static fy7 d(int i, String str) {
        fy7 fy7Var = new fy7(4, true);
        fy7Var.c = i;
        fy7Var.e = str;
        return fy7Var;
    }

    @Override // la
    public final boolean a(la laVar) {
        if (this == laVar) {
            return true;
        }
        if (fy7.class != laVar.getClass()) {
            return false;
        }
        fy7 fy7Var = (fy7) laVar;
        return this.c == fy7Var.c && this.d == fy7Var.d && this.h == fy7Var.h && this.i == fy7Var.i && Objects.equals(this.e, fy7Var.e) && Objects.equals(this.f, fy7Var.f) && this.g == fy7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fy7.class != obj.getClass()) {
            return false;
        }
        fy7 fy7Var = (fy7) obj;
        if (this.c != fy7Var.c || this.h != fy7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != fy7Var.d || !Objects.equals(this.e, fy7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, fy7Var.f)) {
                return false;
            }
        }
        return this.g == fy7Var.g;
    }
}
