// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class t4e {
    public static void a(long j, z58 z58Var, jac[] jacVarArr) {
        int i;
        while (true) {
            if (z58Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (z58Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = z58Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (z58Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = z58Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = z58Var.b + i3;
            if (i3 == -1 || i3 > z58Var.a()) {
                ood.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = z58Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = z58Var.A();
                int H = z58Var.H();
                int m = H == 49 ? z58Var.m() : 0;
                int A4 = z58Var.A();
                if (H == 47) {
                    z58Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, z58Var, jacVarArr);
                }
            }
            z58Var.N(i4);
        }
    }

    public static void b(long j, z58 z58Var, jac[] jacVarArr) {
        int A = z58Var.A();
        if ((A & 64) != 0) {
            z58Var.O(1);
            int i = (A & 31) * 3;
            int i2 = z58Var.b;
            for (jac jacVar : jacVarArr) {
                z58Var.N(i2);
                jacVar.e(i, z58Var);
                p5f.p(j != -9223372036854775807L);
                jacVar.a(j, 1, i, 0, null);
            }
        }
    }
}
