// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class a2h {
    public static int a(xg1 xg1Var, int i, int i2, int i3) {
        i4h.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        pxg.a(pxg.a(i4, i5), 1 << i3);
        if (xg1Var.b() < i) {
            return -1;
        }
        int f = xg1Var.f(i);
        if (f == i4) {
            if (xg1Var.b() < i2) {
                return -1;
            }
            int f2 = xg1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (xg1Var.b() < i3) {
                    return -1;
                }
                return xg1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(xg1 xg1Var) {
        xg1Var.n(3);
        xg1Var.n(8);
        boolean e = xg1Var.e();
        boolean e2 = xg1Var.e();
        if (e) {
            xg1Var.n(5);
        }
        if (e2) {
            xg1Var.n(6);
        }
    }

    public static void c(xg1 xg1Var) {
        int i;
        int f;
        int f2 = xg1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            xg1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(xg1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            xg1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (xg1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (xg1Var.e()) {
                    xg1Var.n(7);
                    f = 0;
                } else {
                    if (xg1Var.f(2) == 3 && xg1Var.f(i3) * i != 0) {
                        xg1Var.m();
                    }
                    f = xg1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        xg1Var.m();
                    }
                    xg1Var.m();
                }
                if (f != 0 && f != 180 && xg1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
