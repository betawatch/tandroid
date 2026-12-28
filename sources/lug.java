// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class lug {
    public static void a(long j, z68 z68Var, axe[] axeVarArr) {
        int i;
        while (true) {
            if (z68Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (z68Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = z68Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (z68Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = z68Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = z68Var.b + i3;
            if (i3 == -1 || i3 > z68Var.a()) {
                cdg.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = z68Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = z68Var.A();
                int H = z68Var.H();
                int m = H == 49 ? z68Var.m() : 0;
                int A4 = z68Var.A();
                if (H == 47) {
                    z68Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, z68Var, axeVarArr);
                }
            }
            z68Var.N(i4);
        }
    }

    public static void b(long j, z68 z68Var, axe[] axeVarArr) {
        int A = z68Var.A();
        if ((A & 64) != 0) {
            z68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = z68Var.b;
            for (axe axeVar : axeVarArr) {
                z68Var.N(i2);
                axeVar.e(i, z68Var);
                evh.q(j != -9223372036854775807L);
                axeVar.a(j, 1, i, 0, null);
            }
        }
    }
}
