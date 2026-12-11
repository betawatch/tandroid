// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class m4e {
    public static void a(long j, o58 o58Var, dac[] dacVarArr) {
        int i;
        while (true) {
            if (o58Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (o58Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = o58Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (o58Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = o58Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = o58Var.b + i3;
            if (i3 == -1 || i3 > o58Var.a()) {
                hod.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = o58Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = o58Var.A();
                int H = o58Var.H();
                int m = H == 49 ? o58Var.m() : 0;
                int A4 = o58Var.A();
                if (H == 47) {
                    o58Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, o58Var, dacVarArr);
                }
            }
            o58Var.N(i4);
        }
    }

    public static void b(long j, o58 o58Var, dac[] dacVarArr) {
        int A = o58Var.A();
        if ((A & 64) != 0) {
            o58Var.O(1);
            int i = (A & 31) * 3;
            int i2 = o58Var.b;
            for (dac dacVar : dacVarArr) {
                o58Var.N(i2);
                dacVar.e(i, o58Var);
                g5f.p(j != -9223372036854775807L);
                dacVar.a(j, 1, i, 0, null);
            }
        }
    }
}
