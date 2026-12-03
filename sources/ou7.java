// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ou7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public tu7 g;
    public int h;
    public boolean i;

    public static ou7 b(int i, String str, boolean z) {
        ou7 ou7Var = new ou7(1, true);
        ou7Var.c = i;
        ou7Var.e = str;
        ou7Var.i = z;
        return ou7Var;
    }

    public static ou7 c(int i, String str, String str2) {
        ou7 ou7Var = new ou7(5, true);
        ou7Var.c = i;
        ou7Var.e = str;
        ou7Var.f = str2;
        return ou7Var;
    }

    public static ou7 d(int i, String str) {
        ou7 ou7Var = new ou7(4, true);
        ou7Var.c = i;
        ou7Var.e = str;
        return ou7Var;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this == kaVar) {
            return true;
        }
        if (ou7.class != kaVar.getClass()) {
            return false;
        }
        ou7 ou7Var = (ou7) kaVar;
        return this.c == ou7Var.c && this.d == ou7Var.d && this.h == ou7Var.h && this.i == ou7Var.i && Objects.equals(this.e, ou7Var.e) && Objects.equals(this.f, ou7Var.f) && this.g == ou7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ou7.class != obj.getClass()) {
            return false;
        }
        ou7 ou7Var = (ou7) obj;
        if (this.c != ou7Var.c || this.h != ou7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != ou7Var.d || !Objects.equals(this.e, ou7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, ou7Var.f)) {
                return false;
            }
        }
        return this.g == ou7Var.g;
    }
}
