// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class f0h {
    public static iq a(td8 td8Var) {
        int m = td8Var.m();
        if (td8Var.m() != 1684108385) {
            flf.g("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m2 = td8Var.m();
        byte[] bArr = q11.a;
        int i = m2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            g09.q(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        td8Var.O(4);
        int i2 = m - 16;
        byte[] bArr2 = new byte[i2];
        td8Var.k(0, i2, bArr2);
        return new iq(3, str, null, bArr2);
    }

    public static pnd b(int i, td8 td8Var, String str) {
        int m = td8Var.m();
        if (td8Var.m() == 1684108385 && m >= 22) {
            td8Var.O(10);
            int H = td8Var.H();
            if (H > 0) {
                String valueOf = String.valueOf(H);
                int H2 = td8Var.H();
                if (H2 > 0) {
                    valueOf = valueOf + "/" + H2;
                }
                return new pnd(str, null, r06.u(valueOf));
            }
        }
        flf.g("MetadataUtil", "Failed to parse index/count attribute: ".concat(z66.e(i)));
        return null;
    }

    public static int c(td8 td8Var) {
        int m = td8Var.m();
        if (td8Var.m() == 1684108385) {
            td8Var.O(8);
            int i = m - 16;
            if (i == 1) {
                return td8Var.A();
            }
            if (i == 2) {
                return td8Var.H();
            }
            if (i == 3) {
                return td8Var.D();
            }
            if (i == 4 && (td8Var.j() & 128) == 0) {
                return td8Var.E();
            }
        }
        flf.g("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static xx5 d(int i, String str, td8 td8Var, boolean z, boolean z2) {
        int c = c(td8Var);
        if (z2) {
            c = Math.min(1, c);
        }
        if (c >= 0) {
            return z ? new pnd(str, null, r06.u(Integer.toString(c))) : new nr2("und", str, Integer.toString(c));
        }
        flf.g("MetadataUtil", "Failed to parse uint8 attribute: ".concat(z66.e(i)));
        return null;
    }

    public static pnd e(int i, td8 td8Var, String str) {
        int m = td8Var.m();
        if (td8Var.m() == 1684108385) {
            td8Var.O(8);
            return new pnd(str, null, r06.u(td8Var.w(m - 16)));
        }
        flf.g("MetadataUtil", "Failed to parse text attribute: ".concat(z66.e(i)));
        return null;
    }

    public static void f(int i, ys7 ys7Var, ax4 ax4Var, ys7 ys7Var2, ys7... ys7VarArr) {
        if (ys7Var2 == null) {
            ys7Var2 = new ys7(new ws7[0]);
        }
        if (ys7Var != null) {
            p06 p = r06.p();
            for (ws7 ws7Var : ys7Var.a) {
                if (dz6.class.isAssignableFrom(ws7Var.getClass())) {
                    p.c((ws7) dz6.class.cast(ws7Var));
                }
            }
            uv4 listIterator = p.g().listIterator(0);
            while (listIterator.hasNext()) {
                dz6 dz6Var = (dz6) listIterator.next();
                if (!dz6Var.a.equals("com.android.capture.fps") || i == 2) {
                    ys7Var2 = ys7Var2.a(dz6Var);
                }
            }
        }
        for (ys7 ys7Var3 : ys7VarArr) {
            ys7Var2 = ys7Var2.b(ys7Var3);
        }
        if (ys7Var2.a.length > 0) {
            ax4Var.l = ys7Var2;
        }
    }
}
