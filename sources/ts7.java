// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ts7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public ys7 g;
    public int h;
    public boolean i;

    public static ts7 b(int i, String str, boolean z) {
        ts7 ts7Var = new ts7(1, true);
        ts7Var.c = i;
        ts7Var.e = str;
        ts7Var.i = z;
        return ts7Var;
    }

    public static ts7 c(int i, String str, String str2) {
        ts7 ts7Var = new ts7(5, true);
        ts7Var.c = i;
        ts7Var.e = str;
        ts7Var.f = str2;
        return ts7Var;
    }

    public static ts7 d(int i, String str) {
        ts7 ts7Var = new ts7(4, true);
        ts7Var.c = i;
        ts7Var.e = str;
        return ts7Var;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this == kaVar) {
            return true;
        }
        if (ts7.class != kaVar.getClass()) {
            return false;
        }
        ts7 ts7Var = (ts7) kaVar;
        return this.c == ts7Var.c && this.d == ts7Var.d && this.h == ts7Var.h && this.i == ts7Var.i && Objects.equals(this.e, ts7Var.e) && Objects.equals(this.f, ts7Var.f) && this.g == ts7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ts7.class != obj.getClass()) {
            return false;
        }
        ts7 ts7Var = (ts7) obj;
        if (this.c != ts7Var.c || this.h != ts7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != ts7Var.d || !Objects.equals(this.e, ts7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, ts7Var.f)) {
                return false;
            }
        }
        return this.g == ts7Var.g;
    }
}
