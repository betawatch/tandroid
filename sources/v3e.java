// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class v3e {
    public static void a(long j, l48 l48Var, j9c[] j9cVarArr) {
        int i;
        while (true) {
            if (l48Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (l48Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = l48Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (l48Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = l48Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = l48Var.b + i3;
            if (i3 == -1 || i3 > l48Var.a()) {
                qnd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = l48Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = l48Var.A();
                int H = l48Var.H();
                int m = H == 49 ? l48Var.m() : 0;
                int A4 = l48Var.A();
                if (H == 47) {
                    l48Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, l48Var, j9cVarArr);
                }
            }
            l48Var.N(i4);
        }
    }

    public static void b(long j, l48 l48Var, j9c[] j9cVarArr) {
        int A = l48Var.A();
        if ((A & 64) != 0) {
            l48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = l48Var.b;
            for (j9c j9cVar : j9cVarArr) {
                l48Var.N(i2);
                j9cVar.e(i, l48Var);
                q4f.p(j != -9223372036854775807L);
                j9cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
