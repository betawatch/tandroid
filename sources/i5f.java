// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class i5f {
    public static jp a(t68 t68Var) {
        int m = t68Var.m();
        if (t68Var.m() != 1684108385) {
            lqd.f("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = t68Var.m();
        byte[] bArr = i01.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            dt8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        t68Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        t68Var.k(0, i2, bArr2);
        return new jp(3, str, null, bArr2);
    }

    public static pvb b(int i, t68 t68Var, String str) {
        int m = t68Var.m();
        if (t68Var.m() == 1684108385 && m >= 22) {
            t68Var.O(10);
            int H = t68Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = t68Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new pvb(str, null, zu5.u(valueOf));
            }
        }
        lqd.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(w06.e(i)));
        return null;
    }

    public static int c(t68 t68Var) {
        int m = t68Var.m();
        if (t68Var.m() == 1684108385) {
            t68Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return t68Var.A();
            }
            if (i == 2) {
                return t68Var.H();
            }
            if (i == 3) {
                return t68Var.D();
            }
            if (i == 4 && (t68Var.j() & 128) == 0) {
                return t68Var.E();
            }
        }
        lqd.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static hs5 d(int i, String str, t68 t68Var, boolean z, boolean z2) {
        int c = c(t68Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new pvb(str, null, zu5.u(Integer.toString(c))) : new pp2("und", str, Integer.toString(c));
        }
        lqd.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(w06.e(i)));
        return null;
    }

    public static pvb e(int i, t68 t68Var, String str) {
        int m = t68Var.m();
        if (t68Var.m() == 1684108385) {
            t68Var.O(8);
            return new pvb(str, null, zu5.u(t68Var.w(m - 16)));
        }
        lqd.f("MetadataUtil", "Failed to parse text attribute: ".concat(w06.e(i)));
        return null;
    }

    public static void f(int i, lm7 lm7Var, hs4 hs4Var, lm7 lm7Var2, lm7... lm7VarArr) {
        if (lm7Var2 == null) {
            lm7Var2 = new lm7(new jm7[0]);
        }
        if (lm7Var != null) {
            wu5 p = zu5.p();
            for (jm7 jm7Var : lm7Var.a) {
                if (qs6.class.isAssignableFrom(jm7Var.getClass())) {
                    p.c((jm7) qs6.class.cast(jm7Var));
                }
            }
            xu5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                qs6 qs6Var = (qs6) listIterator.next();
                if (!qs6Var.a.equals("com.android.capture.fps") || i == 2) {
                    lm7Var2 = lm7Var2.a(qs6Var);
                }
            }
        }
        for (lm7 lm7Var3 : lm7VarArr) {
            lm7Var2 = lm7Var2.b(lm7Var3);
        }
        if (lm7Var2.a.length > 0) {
            hs4Var.l = lm7Var2;
        }
    }
}
