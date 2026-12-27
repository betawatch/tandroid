// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r91 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public r91(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static r91 b(int i, long j, String str, int i2) {
        r91 r91Var = new r91(11);
        r91Var.f = i;
        r91Var.d = str;
        r91Var.g = j;
        r91Var.h = i2;
        r91Var.j = false;
        return r91Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || r91.class != obj.getClass()) {
                return false;
            }
            r91 r91Var = (r91) obj;
            int i = this.a;
            if (i != r91Var.a) {
                return false;
            }
            if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                if (i == 3) {
                    return Objects.equals(this.d, r91Var.d);
                }
                if (i == 1) {
                    return Objects.equals(this.e, r91Var.e);
                }
                if (i == 11) {
                    if (this.f != r91Var.f || this.g != r91Var.g) {
                        return false;
                    }
                } else if (i != 7 || this.c != r91Var.c) {
                    return false;
                }
            }
        }
        return true;
    }

    public r91(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public r91(int i) {
        super(i, true);
        this.c = -1;
    }
}
