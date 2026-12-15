// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ay7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public fy7 g;
    public int h;
    public boolean i;

    public static ay7 b(int i, String str, boolean z) {
        ay7 ay7Var = new ay7(1, true);
        ay7Var.c = i;
        ay7Var.e = str;
        ay7Var.i = z;
        return ay7Var;
    }

    public static ay7 c(int i, String str, String str2) {
        ay7 ay7Var = new ay7(5, true);
        ay7Var.c = i;
        ay7Var.e = str;
        ay7Var.f = str2;
        return ay7Var;
    }

    public static ay7 d(int i, String str) {
        ay7 ay7Var = new ay7(4, true);
        ay7Var.c = i;
        ay7Var.e = str;
        return ay7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (ay7.class != naVar.getClass()) {
            return false;
        }
        ay7 ay7Var = (ay7) naVar;
        return this.c == ay7Var.c && this.d == ay7Var.d && this.h == ay7Var.h && this.i == ay7Var.i && Objects.equals(this.e, ay7Var.e) && Objects.equals(this.f, ay7Var.f) && this.g == ay7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ay7.class != obj.getClass()) {
            return false;
        }
        ay7 ay7Var = (ay7) obj;
        if (this.c != ay7Var.c || this.h != ay7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != ay7Var.d || !Objects.equals(this.e, ay7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, ay7Var.f)) {
                return false;
            }
        }
        return this.g == ay7Var.g;
    }
}
