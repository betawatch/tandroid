// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qs7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public vs7 g;
    public int h;
    public boolean i;

    public static qs7 b(int i, String str, boolean z) {
        qs7 qs7Var = new qs7(1, true);
        qs7Var.c = i;
        qs7Var.e = str;
        qs7Var.i = z;
        return qs7Var;
    }

    public static qs7 c(int i, String str, String str2) {
        qs7 qs7Var = new qs7(5, true);
        qs7Var.c = i;
        qs7Var.e = str;
        qs7Var.f = str2;
        return qs7Var;
    }

    public static qs7 d(int i, String str) {
        qs7 qs7Var = new qs7(4, true);
        qs7Var.c = i;
        qs7Var.e = str;
        return qs7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (qs7.class != naVar.getClass()) {
            return false;
        }
        qs7 qs7Var = (qs7) naVar;
        return this.c == qs7Var.c && this.d == qs7Var.d && this.h == qs7Var.h && this.i == qs7Var.i && Objects.equals(this.e, qs7Var.e) && Objects.equals(this.f, qs7Var.f) && this.g == qs7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qs7.class != obj.getClass()) {
            return false;
        }
        qs7 qs7Var = (qs7) obj;
        if (this.c != qs7Var.c || this.h != qs7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != qs7Var.d || !Objects.equals(this.e, qs7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, qs7Var.f)) {
                return false;
            }
        }
        return this.g == qs7Var.g;
    }
}
