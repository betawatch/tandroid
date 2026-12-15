// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class o6e {
    public static void a(long j, s68 s68Var, dcc[] dccVarArr) {
        int i;
        while (true) {
            if (s68Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (s68Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = s68Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (s68Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = s68Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = s68Var.b + i3;
            if (i3 == -1 || i3 > s68Var.a()) {
                jqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = s68Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = s68Var.A();
                int H = s68Var.H();
                int m = H == 49 ? s68Var.m() : 0;
                int A4 = s68Var.A();
                if (H == 47) {
                    s68Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, s68Var, dccVarArr);
                }
            }
            s68Var.N(i4);
        }
    }

    public static void b(long j, s68 s68Var, dcc[] dccVarArr) {
        int A = s68Var.A();
        if ((A & 64) != 0) {
            s68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = s68Var.b;
            for (dcc dccVar : dccVarArr) {
                s68Var.N(i2);
                dccVar.e(i, s68Var);
                k7f.p(j != -9223372036854775807L);
                dccVar.a(j, 1, i, 0, null);
            }
        }
    }
}
