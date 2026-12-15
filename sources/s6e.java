// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class s6e {
    public static void a(long j, v68 v68Var, hcc[] hccVarArr) {
        int i;
        while (true) {
            if (v68Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (v68Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = v68Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (v68Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = v68Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = v68Var.b + i3;
            if (i3 == -1 || i3 > v68Var.a()) {
                nqd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = v68Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = v68Var.A();
                int H = v68Var.H();
                int m = H == 49 ? v68Var.m() : 0;
                int A4 = v68Var.A();
                if (H == 47) {
                    v68Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, v68Var, hccVarArr);
                }
            }
            v68Var.N(i4);
        }
    }

    public static void b(long j, v68 v68Var, hcc[] hccVarArr) {
        int A = v68Var.A();
        if ((A & 64) != 0) {
            v68Var.O(1);
            int i = (A & 31) * 3;
            int i2 = v68Var.b;
            for (hcc hccVar : hccVarArr) {
                v68Var.N(i2);
                hccVar.e(i, v68Var);
                o7f.p(j != -9223372036854775807L);
                hccVar.a(j, 1, i, 0, null);
            }
        }
    }
}
