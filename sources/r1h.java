// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class r1h {
    public static iq a(te8 te8Var) {
        int m = te8Var.m();
        if (te8Var.m() != 1684108385) {
            rmf.g("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = te8Var.m();
        byte[] bArr = r11.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            g19.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        te8Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        te8Var.k(0, i2, bArr2);
        return new iq(3, str, null, bArr2);
    }

    public static yod b(int i, te8 te8Var, String str) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385 && m >= 22) {
            te8Var.O(10);
            int H = te8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = te8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new yod(str, null, t06.u(valueOf));
            }
        }
        rmf.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(b76.e(i)));
        return null;
    }

    public static int c(te8 te8Var) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385) {
            te8Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return te8Var.A();
            }
            if (i == 2) {
                return te8Var.H();
            }
            if (i == 3) {
                return te8Var.D();
            }
            if (i == 4 && (te8Var.j() & 128) == 0) {
                return te8Var.E();
            }
        }
        rmf.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static zx5 d(int i, String str, te8 te8Var, boolean z, boolean z2) {
        int c = c(te8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new yod(str, null, t06.u(Integer.toString(c))) : new or2("und", str, Integer.toString(c));
        }
        rmf.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(b76.e(i)));
        return null;
    }

    public static yod e(int i, te8 te8Var, String str) {
        int m = te8Var.m();
        if (te8Var.m() == 1684108385) {
            te8Var.O(8);
            return new yod(str, null, t06.u(te8Var.w(m - 16)));
        }
        rmf.g("MetadataUtil", "Failed to parse text attribute: ".concat(b76.e(i)));
        return null;
    }

    public static void f(int i, mt7 mt7Var, bx4 bx4Var, mt7 mt7Var2, mt7... mt7VarArr) {
        if (mt7Var2 == null) {
            mt7Var2 = new mt7(new kt7[0]);
        }
        if (mt7Var != null) {
            r06 p = t06.p();
            for (kt7 kt7Var : mt7Var.a) {
                if (rz6.class.isAssignableFrom(kt7Var.getClass())) {
                    p.c((kt7) rz6.class.cast(kt7Var));
                }
            }
            vv4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                rz6 rz6Var = (rz6) listIterator.next();
                if (!rz6Var.a.equals("com.android.capture.fps") || i == 2) {
                    mt7Var2 = mt7Var2.a(rz6Var);
                }
            }
        }
        for (mt7 mt7Var3 : mt7VarArr) {
            mt7Var2 = mt7Var2.b(mt7Var3);
        }
        if (mt7Var2.a.length > 0) {
            bx4Var.l = mt7Var2;
        }
    }
}
