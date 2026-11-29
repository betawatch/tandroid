// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class tyd {
    public static void a(long j, n08 n08Var, y4c[] y4cVarArr) {
        int i;
        while (true) {
            if (n08Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (n08Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = n08Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (n08Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = n08Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = n08Var.b + i3;
            if (i3 == -1 || i3 > n08Var.a()) {
                rid.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = n08Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = n08Var.A();
                int H = n08Var.H();
                int m = H == 49 ? n08Var.m() : 0;
                int A4 = n08Var.A();
                if (H == 47) {
                    n08Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, n08Var, y4cVarArr);
                }
            }
            n08Var.N(i4);
        }
    }

    public static void b(long j, n08 n08Var, y4c[] y4cVarArr) {
        int A = n08Var.A();
        if ((A & 64) != 0) {
            n08Var.O(1);
            int i = (A & 31) * 3;
            int i2 = n08Var.b;
            for (y4c y4cVar : y4cVarArr) {
                n08Var.N(i2);
                y4cVar.e(i, n08Var);
                kze.p(j != -9223372036854775807L);
                y4cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
