// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class n2f {
    public static bp a(r48 r48Var) {
        int m = r48Var.m();
        if (r48Var.m() != 1684108385) {
            vnd.f("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = r48Var.m();
        byte[] bArr = d01.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            f10.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        r48Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        r48Var.k(0, i2, bArr2);
        return new bp(3, str, null, bArr2);
    }

    public static btb b(int i, r48 r48Var, String str) {
        int m = r48Var.m();
        if (r48Var.m() == 1684108385 && m >= 22) {
            r48Var.O(10);
            int H = r48Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = r48Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new btb(str, null, ys5.u(valueOf));
            }
        }
        vnd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(vy5.e(i)));
        return null;
    }

    public static int c(r48 r48Var) {
        int m = r48Var.m();
        if (r48Var.m() == 1684108385) {
            r48Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return r48Var.A();
            }
            if (i == 2) {
                return r48Var.H();
            }
            if (i == 3) {
                return r48Var.D();
            }
            if (i == 4 && (r48Var.j() & 128) == 0) {
                return r48Var.E();
            }
        }
        vnd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static gq5 d(int i, String str, r48 r48Var, boolean z, boolean z2) {
        int c = c(r48Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new btb(str, null, ys5.u(Integer.toString(c))) : new yo2("und", str, Integer.toString(c));
        }
        vnd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(vy5.e(i)));
        return null;
    }

    public static btb e(int i, r48 r48Var, String str) {
        int m = r48Var.m();
        if (r48Var.m() == 1684108385) {
            r48Var.O(8);
            return new btb(str, null, ys5.u(r48Var.w(m - 16)));
        }
        vnd.f("MetadataUtil", "Failed to parse text attribute: ".concat(vy5.e(i)));
        return null;
    }

    public static void f(int i, rk7 rk7Var, nr4 nr4Var, rk7 rk7Var2, rk7... rk7VarArr) {
        if (rk7Var2 == null) {
            rk7Var2 = new rk7(new pk7[0]);
        }
        if (rk7Var != null) {
            vs5 p = ys5.p();
            for (pk7 pk7Var : rk7Var.a) {
                if (nq6.class.isAssignableFrom(pk7Var.getClass())) {
                    p.c((pk7) nq6.class.cast(pk7Var));
                }
            }
            ws5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                nq6 nq6Var = (nq6) listIterator.next();
                if (!nq6Var.a.equals("com.android.capture.fps") || i == 2) {
                    rk7Var2 = rk7Var2.a(nq6Var);
                }
            }
        }
        for (rk7 rk7Var3 : rk7VarArr) {
            rk7Var2 = rk7Var2.b(rk7Var3);
        }
        if (rk7Var2.a.length > 0) {
            nr4Var.l = rk7Var2;
        }
    }
}
