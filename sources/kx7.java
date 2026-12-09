// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public px7 g;
    public int h;
    public boolean i;

    public static kx7 b(int i, String str, boolean z) {
        kx7 kx7Var = new kx7(1, true);
        kx7Var.c = i;
        kx7Var.e = str;
        kx7Var.i = z;
        return kx7Var;
    }

    public static kx7 c(int i, String str, String str2) {
        kx7 kx7Var = new kx7(5, true);
        kx7Var.c = i;
        kx7Var.e = str;
        kx7Var.f = str2;
        return kx7Var;
    }

    public static kx7 d(int i, String str) {
        kx7 kx7Var = new kx7(4, true);
        kx7Var.c = i;
        kx7Var.e = str;
        return kx7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (kx7.class != naVar.getClass()) {
            return false;
        }
        kx7 kx7Var = (kx7) naVar;
        return this.c == kx7Var.c && this.d == kx7Var.d && this.h == kx7Var.h && this.i == kx7Var.i && Objects.equals(this.e, kx7Var.e) && Objects.equals(this.f, kx7Var.f) && this.g == kx7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kx7.class != obj.getClass()) {
            return false;
        }
        kx7 kx7Var = (kx7) obj;
        if (this.c != kx7Var.c || this.h != kx7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != kx7Var.d || !Objects.equals(this.e, kx7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, kx7Var.f)) {
                return false;
            }
        }
        return this.g == kx7Var.g;
    }
}
