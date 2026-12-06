// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fw7 extends ma {
    public int c;
    public int d;
    public String e;
    public String f;
    public kw7 g;
    public int h;
    public boolean i;

    public static fw7 b(int i, String str, boolean z) {
        fw7 fw7Var = new fw7(1, true);
        fw7Var.c = i;
        fw7Var.e = str;
        fw7Var.i = z;
        return fw7Var;
    }

    public static fw7 c(int i, String str, String str2) {
        fw7 fw7Var = new fw7(5, true);
        fw7Var.c = i;
        fw7Var.e = str;
        fw7Var.f = str2;
        return fw7Var;
    }

    public static fw7 d(int i, String str) {
        fw7 fw7Var = new fw7(4, true);
        fw7Var.c = i;
        fw7Var.e = str;
        return fw7Var;
    }

    @Override // ma
    public final boolean a(ma maVar) {
        if (this == maVar) {
            return true;
        }
        if (fw7.class != maVar.getClass()) {
            return false;
        }
        fw7 fw7Var = (fw7) maVar;
        return this.c == fw7Var.c && this.d == fw7Var.d && this.h == fw7Var.h && this.i == fw7Var.i && Objects.equals(this.e, fw7Var.e) && Objects.equals(this.f, fw7Var.f) && this.g == fw7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fw7.class != obj.getClass()) {
            return false;
        }
        fw7 fw7Var = (fw7) obj;
        if (this.c != fw7Var.c || this.h != fw7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != fw7Var.d || !Objects.equals(this.e, fw7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, fw7Var.f)) {
                return false;
            }
        }
        return this.g == fw7Var.g;
    }
}
