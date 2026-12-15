// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class e6e {
    public static void a(long j, p68 p68Var, wbc[] wbcVarArr) {
        int i;
        while (true) {
            if (p68Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (p68Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = p68Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (p68Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = p68Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = p68Var.b + i3;
            if (i3 == -1 || i3 > p68Var.a()) {
                zpd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = p68Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = p68Var.A();
                int H = p68Var.H();
                int m = H == 49 ? p68Var.m() : 0;
                int A4 = p68Var.A();
                if (H == 47) {
                    p68Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, p68Var, wbcVarArr);
                }
            }
            p68Var.N(i4);
        }
    }

    public static void b(long j, p68 p68Var, wbc[] wbcVarArr) {
        int A = p68Var.A();
        if ((A & 64) != 0) {
            p68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = p68Var.b;
            for (wbc wbcVar : wbcVarArr) {
                p68Var.N(i2);
                wbcVar.e(i, p68Var);
                a7f.p(j != -9223372036854775807L);
                wbcVar.a(j, 1, i, 0, null);
            }
        }
    }
}
