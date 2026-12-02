// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class g1e {
    public static void a(long j, n28 n28Var, c7c[] c7cVarArr) {
        int i;
        while (true) {
            if (n28Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (n28Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = n28Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (n28Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = n28Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = n28Var.b + i3;
            if (i3 == -1 || i3 > n28Var.a()) {
                bld.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = n28Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = n28Var.A();
                int H = n28Var.H();
                int m = H == 49 ? n28Var.m() : 0;
                int A4 = n28Var.A();
                if (H == 47) {
                    n28Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, n28Var, c7cVarArr);
                }
            }
            n28Var.N(i4);
        }
    }

    public static void b(long j, n28 n28Var, c7c[] c7cVarArr) {
        int A = n28Var.A();
        if ((A & 64) != 0) {
            n28Var.O(1);
            int i = (A & 31) * 3;
            int i2 = n28Var.b;
            for (c7c c7cVar : c7cVarArr) {
                n28Var.N(i2);
                c7cVar.e(i, n28Var);
                y1f.p(j != -9223372036854775807L);
                c7cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
