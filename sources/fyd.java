// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class fyd {
    public static void a(long j, b08 b08Var, o4c[] o4cVarArr) {
        int i;
        while (true) {
            if (b08Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (b08Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = b08Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (b08Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = b08Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = b08Var.b + i3;
            if (i3 == -1 || i3 > b08Var.a()) {
                bid.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = b08Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = b08Var.A();
                int H = b08Var.H();
                int m = H == 49 ? b08Var.m() : 0;
                int A4 = b08Var.A();
                if (H == 47) {
                    b08Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, b08Var, o4cVarArr);
                }
            }
            b08Var.N(i4);
        }
    }

    public static void b(long j, b08 b08Var, o4c[] o4cVarArr) {
        int A = b08Var.A();
        if ((A & 64) != 0) {
            b08Var.O(1);
            int i = (A & 31) * 3;
            int i2 = b08Var.b;
            for (o4c o4cVar : o4cVarArr) {
                b08Var.N(i2);
                o4cVar.e(i, b08Var);
                yye.p(j != -9223372036854775807L);
                o4cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
