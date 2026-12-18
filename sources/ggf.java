// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ggf {
    public static int a(eg1 eg1Var, int i, int i2, int i3) {
        nif.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        sbf.a(sbf.a(i4, i5), 1 << i3);
        if (eg1Var.b() < i) {
            return -1;
        }
        int f = eg1Var.f(i);
        if (f == i4) {
            if (eg1Var.b() < i2) {
                return -1;
            }
            int f2 = eg1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (eg1Var.b() < i3) {
                    return -1;
                }
                return eg1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(eg1 eg1Var) {
        eg1Var.n(3);
        eg1Var.n(8);
        boolean e = eg1Var.e();
        boolean e2 = eg1Var.e();
        if (e) {
            eg1Var.n(5);
        }
        if (e2) {
            eg1Var.n(6);
        }
    }

    public static void c(eg1 eg1Var) {
        int i;
        int f;
        int f2 = eg1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            eg1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(eg1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            eg1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (eg1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (eg1Var.e()) {
                    eg1Var.n(7);
                    f = 0;
                } else {
                    if (eg1Var.f(2) == 3 && eg1Var.f(i3) * i != 0) {
                        eg1Var.m();
                    }
                    f = eg1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        eg1Var.m();
                    }
                    eg1Var.m();
                }
                if (f != 0 && f != 180 && eg1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
