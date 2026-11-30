// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qwe {
    public static io a(b08 b08Var) {
        int m = b08Var.m();
        if (b08Var.m() != 1684108385) {
            bid.f("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = b08Var.m();
        byte[] bArr = az0.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            b00.p(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        b08Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        b08Var.k(0, i2, bArr2);
        return new io(3, str, null, bArr2);
    }

    public static ynb b(int i, b08 b08Var, String str) {
        int m = b08Var.m();
        if (b08Var.m() == 1684108385 && m >= 22) {
            b08Var.O(10);
            int H = b08Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = b08Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new ynb(str, null, op5.u(valueOf));
            }
        }
        bid.f("MetadataUtil", "Failed to parse index/count attribute: ".concat(jv5.e(i)));
        return null;
    }

    public static int c(b08 b08Var) {
        int m = b08Var.m();
        if (b08Var.m() == 1684108385) {
            b08Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return b08Var.A();
            }
            if (i == 2) {
                return b08Var.H();
            }
            if (i == 3) {
                return b08Var.D();
            }
            if (i == 4 && (b08Var.j() & 128) == 0) {
                return b08Var.E();
            }
        }
        bid.f("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static vm5 d(int i, String str, b08 b08Var, boolean z, boolean z2) {
        int c = c(b08Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new ynb(str, null, op5.u(Integer.toString(c))) : new nn2("und", str, Integer.toString(c));
        }
        bid.f("MetadataUtil", "Failed to parse uint8 attribute: ".concat(jv5.e(i)));
        return null;
    }

    public static ynb e(int i, b08 b08Var, String str) {
        int m = b08Var.m();
        if (b08Var.m() == 1684108385) {
            b08Var.O(8);
            return new ynb(str, null, op5.u(b08Var.w(m - 16)));
        }
        bid.f("MetadataUtil", "Failed to parse text attribute: ".concat(jv5.e(i)));
        return null;
    }

    public static void f(int i, ch7 ch7Var, hp4 hp4Var, ch7 ch7Var2, ch7... ch7VarArr) {
        if (ch7Var2 == null) {
            ch7Var2 = new ch7(new ah7[0]);
        }
        if (ch7Var != null) {
            lp5 p = op5.p();
            for (ah7 ah7Var : ch7Var.a) {
                if (cn6.class.isAssignableFrom(ah7Var.getClass())) {
                    p.c((ah7) cn6.class.cast(ah7Var));
                }
            }
            mp5 listIterator = p.f().listIterator(0);
            while (listIterator.hasNext()) {
                cn6 cn6Var = (cn6) listIterator.next();
                if (!cn6Var.a.equals("com.android.capture.fps") || i == 2) {
                    ch7Var2 = ch7Var2.a(cn6Var);
                }
            }
        }
        for (ch7 ch7Var3 : ch7VarArr) {
            ch7Var2 = ch7Var2.b(ch7Var3);
        }
        if (ch7Var2.a.length > 0) {
            hp4Var.l = ch7Var2;
        }
    }
}
