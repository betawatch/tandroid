// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class m3g {
    public static void a(long j, te8 te8Var, z5e[] z5eVarArr) {
        int i;
        while (true) {
            if (te8Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (te8Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = te8Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (te8Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = te8Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = te8Var.b + i3;
            if (i3 == -1 || i3 > te8Var.a()) {
                rmf.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = te8Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = te8Var.A();
                int H = te8Var.H();
                int m = H == 49 ? te8Var.m() : 0;
                int A4 = te8Var.A();
                if (H == 47) {
                    te8Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, te8Var, z5eVarArr);
                }
            }
            te8Var.N(i4);
        }
    }

    public static void b(long j, te8 te8Var, z5e[] z5eVarArr) {
        int A = te8Var.A();
        if ((A & 64) != 0) {
            te8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = te8Var.b;
            for (z5e z5eVar : z5eVarArr) {
                te8Var.N(i2);
                z5eVar.e(i, te8Var);
                i4h.q(j != -9223372036854775807L);
                z5eVar.a(j, 1, i, 0, null);
            }
        }
    }
}
