// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class q6e {
    public static void a(long j, t68 t68Var, fcc[] fccVarArr) {
        int i;
        while (true) {
            if (t68Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (t68Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = t68Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (t68Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = t68Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = t68Var.b + i3;
            if (i3 == -1 || i3 > t68Var.a()) {
                lqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = t68Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = t68Var.A();
                int H = t68Var.H();
                int m = H == 49 ? t68Var.m() : 0;
                int A4 = t68Var.A();
                if (H == 47) {
                    t68Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, t68Var, fccVarArr);
                }
            }
            t68Var.N(i4);
        }
    }

    public static void b(long j, t68 t68Var, fcc[] fccVarArr) {
        int A = t68Var.A();
        if ((A & 64) != 0) {
            t68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = t68Var.b;
            for (fcc fccVar : fccVarArr) {
                t68Var.N(i2);
                fccVar.e(i, t68Var);
                m7f.p(j != -9223372036854775807L);
                fccVar.a(j, 1, i, 0, null);
            }
        }
    }
}
