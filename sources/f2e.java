// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class f2e {
    public static void a(long j, d38 d38Var, v7c[] v7cVarArr) {
        int i;
        while (true) {
            if (d38Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (d38Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = d38Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (d38Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = d38Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = d38Var.b + i3;
            if (i3 == -1 || i3 > d38Var.a()) {
                amd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = d38Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = d38Var.A();
                int H = d38Var.H();
                int m = H == 49 ? d38Var.m() : 0;
                int A4 = d38Var.A();
                if (H == 47) {
                    d38Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, d38Var, v7cVarArr);
                }
            }
            d38Var.N(i4);
        }
    }

    public static void b(long j, d38 d38Var, v7c[] v7cVarArr) {
        int A = d38Var.A();
        if ((A & 64) != 0) {
            d38Var.O(1);
            int i = (A & 31) * 3;
            int i2 = d38Var.b;
            for (v7c v7cVar : v7cVarArr) {
                d38Var.N(i2);
                v7cVar.e(i, d38Var);
                v2f.p(j != -9223372036854775807L);
                v7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
