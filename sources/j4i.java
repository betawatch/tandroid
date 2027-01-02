// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class j4i {
    public static xp a(r18 r18Var) {
        int m = r18Var.m();
        if (r18Var.m() != 1684108385) {
            dog.g("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = r18Var.m();
        byte[] bArr = a01.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            qm8.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        r18Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        r18Var.k(0, i2, bArr2);
        return new xp(3, str, null, bArr2);
    }

    public static nse b(int i, r18 r18Var, String str) {
        int m = r18Var.m();
        if (r18Var.m() == 1684108385 && m >= 22) {
            r18Var.O(10);
            int H = r18Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = r18Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new nse(str, null, xp5.u(valueOf));
            }
        }
        dog.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(xv5.e(i)));
        return null;
    }

    public static int c(r18 r18Var) {
        int m = r18Var.m();
        if (r18Var.m() == 1684108385) {
            r18Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return r18Var.A();
            }
            if (i == 2) {
                return r18Var.H();
            }
            if (i == 3) {
                return r18Var.D();
            }
            if (i == 4 && (r18Var.j() & 128) == 0) {
                return r18Var.E();
            }
        }
        dog.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static hn5 d(int i, String str, r18 r18Var, boolean z, boolean z2) {
        int c = c(r18Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new nse(str, null, xp5.u(Integer.toString(c))) : new qm2("und", str, Integer.toString(c));
        }
        dog.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(xv5.e(i)));
        return null;
    }

    public static nse e(int i, r18 r18Var, String str) {
        int m = r18Var.m();
        if (r18Var.m() == 1684108385) {
            r18Var.O(8);
            return new nse(str, null, xp5.u(r18Var.w(m - 16)));
        }
        dog.g("MetadataUtil", "Failed to parse text attribute: ".concat(xv5.e(i)));
        return null;
    }

    public static void f(int i, tg7 tg7Var, vo4 vo4Var, tg7 tg7Var2, tg7... tg7VarArr) {
        if (tg7Var2 == null) {
            tg7Var2 = new tg7(new rg7[0]);
        }
        if (tg7Var != null) {
            vp5 p = xp5.p();
            for (rg7 rg7Var : tg7Var.a) {
                if (yn6.class.isAssignableFrom(rg7Var.getClass())) {
                    p.c((rg7) yn6.class.cast(rg7Var));
                }
            }
            sn4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                yn6 yn6Var = (yn6) listIterator.next();
                if (!yn6Var.a.equals("com.android.capture.fps") || i == 2) {
                    tg7Var2 = tg7Var2.a(yn6Var);
                }
            }
        }
        for (tg7 tg7Var3 : tg7VarArr) {
            tg7Var2 = tg7Var2.b(tg7Var3);
        }
        if (tg7Var2.a.length > 0) {
            vo4Var.l = tg7Var2;
        }
    }
}
