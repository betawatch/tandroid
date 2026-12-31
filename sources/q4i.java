// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class q4i {
    public static int a(af1 af1Var, int i, int i2, int i3) {
        a7i.f(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        long j = i4 + i5;
        long j2 = (int) j;
        if (j != j2) {
            throw new ArithmeticException();
        }
        if (j2 + (1 << i3) != ((int) r5)) {
            throw new ArithmeticException();
        }
        if (af1Var.b() < i) {
            return -1;
        }
        int f = af1Var.f(i);
        if (f == i4) {
            if (af1Var.b() < i2) {
                return -1;
            }
            int f2 = af1Var.f(i2);
            f += f2;
            if (f2 == i5) {
                if (af1Var.b() < i3) {
                    return -1;
                }
                return af1Var.f(i3) + f;
            }
        }
        return f;
    }

    public static void b(af1 af1Var) {
        af1Var.n(3);
        af1Var.n(8);
        boolean e = af1Var.e();
        boolean e2 = af1Var.e();
        if (e) {
            af1Var.n(5);
        }
        if (e2) {
            af1Var.n(6);
        }
    }

    public static void c(af1 af1Var) {
        int i;
        int f;
        int f2 = af1Var.f(2);
        int i2 = 6;
        if (f2 == 0) {
            af1Var.n(6);
            return;
        }
        int i3 = 5;
        int a = a(af1Var, 5, 8, 16) + 1;
        if (f2 == 1) {
            af1Var.n(a * 7);
            return;
        }
        if (f2 == 2) {
            if (af1Var.e()) {
                i2 = 8;
                i = 1;
                i3 = 7;
            } else {
                i = 5;
            }
            int i4 = 0;
            while (i4 < a) {
                if (af1Var.e()) {
                    af1Var.n(7);
                    f = 0;
                } else {
                    if (af1Var.f(2) == 3 && af1Var.f(i3) * i != 0) {
                        af1Var.m();
                    }
                    f = af1Var.f(i2) * i;
                    if (f != 0 && f != 180) {
                        af1Var.m();
                    }
                    af1Var.m();
                }
                if (f != 0 && f != 180 && af1Var.e()) {
                    i4++;
                }
                i4++;
            }
        }
    }
}
