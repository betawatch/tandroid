// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class n0h {
    public static int a(wg1 wg1Var, int i, int i2, int i3) {
        v2h.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        fwg.a(fwg.a(i4, i5), 1 << i3);
        if (wg1Var.b() < i) {
            return -1;
        }
        int f = wg1Var.f(i);
        if (f == i4) {
            if (wg1Var.b() < i2) {
                return -1;
            }
            int f2 = wg1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (wg1Var.b() < i3) {
                    return -1;
                }
                return wg1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(wg1 wg1Var) {
        wg1Var.n(3);
        wg1Var.n(8);
        boolean e = wg1Var.e();
        boolean e2 = wg1Var.e();
        if (e) {
            wg1Var.n(5);
        }
        if (e2) {
            wg1Var.n(6);
        }
    }

    public static void c(wg1 wg1Var) {
        int i;
        int f;
        int f2 = wg1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            wg1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(wg1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            wg1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (wg1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (wg1Var.e()) {
                    wg1Var.n(7);
                    f = 0;
                } else {
                    if (wg1Var.f(2) == 3 && wg1Var.f(i3) * i != 0) {
                        wg1Var.m();
                    }
                    f = wg1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        wg1Var.m();
                    }
                    wg1Var.m();
                }
                if (f != 0 && f != 180 && wg1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
