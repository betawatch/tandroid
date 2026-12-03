// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class f2e {
    public static void a(long j, c38 c38Var, u7c[] u7cVarArr) {
        int i;
        while (true) {
            if (c38Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (c38Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = c38Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (c38Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = c38Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = c38Var.b + i3;
            if (i3 == -1 || i3 > c38Var.a()) {
                amd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = c38Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = c38Var.A();
                int H = c38Var.H();
                int m = H == 49 ? c38Var.m() : 0;
                int A4 = c38Var.A();
                if (H == 47) {
                    c38Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, c38Var, u7cVarArr);
                }
            }
            c38Var.N(i4);
        }
    }

    public static void b(long j, c38 c38Var, u7c[] u7cVarArr) {
        int A = c38Var.A();
        if ((A & 64) != 0) {
            c38Var.O(1);
            int i = (A & 31) * 3;
            int i2 = c38Var.b;
            for (u7c u7cVar : u7cVarArr) {
                c38Var.N(i2);
                u7cVar.e(i, c38Var);
                v2f.p(j != -9223372036854775807L);
                u7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
