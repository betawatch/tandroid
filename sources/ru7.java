// default package

import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ru7 {
    public final su7 a = new su7();
    public final r18 b = new r18(0, new byte[65025]);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            su7 su7Var = this.a;
            if (i5 >= su7Var.c) {
                break;
            }
            int[] iArr = su7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(ab3 ab3Var) {
        int i;
        d7i.q(ab3Var != null);
        boolean z = this.e;
        r18 r18Var = this.b;
        if (z) {
            this.e = false;
            r18Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            su7 su7Var = this.a;
            if (i2 < 0) {
                if (su7Var.b(ab3Var, -1L) && su7Var.a(ab3Var, true)) {
                    int i3 = su7Var.d;
                    if ((su7Var.a & 1) == 1 && r18Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        ab3Var.h(i3, false);
                        this.c = i;
                        i2 = i;
                    } catch (EOFException unused) {
                        return false;
                    }
                }
                return false;
            }
            int a = a(i2);
            int i4 = this.c + this.d;
            if (a > 0) {
                r18Var.c(r18Var.c + a);
                try {
                    ab3Var.f(r18Var.a, r18Var.c, a, false);
                    r18Var.M(r18Var.c + a);
                    this.e = su7Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == su7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
