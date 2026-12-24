// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ake {
    public static void a(long j, ye8 ye8Var, vmc[] vmcVarArr) {
        int i;
        while (true) {
            if (ye8Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (ye8Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = ye8Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (ye8Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = ye8Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = ye8Var.b + i3;
            if (i3 == -1 || i3 > ye8Var.a()) {
                j3e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = ye8Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = ye8Var.A();
                int H = ye8Var.H();
                int m = H == 49 ? ye8Var.m() : 0;
                int A4 = ye8Var.A();
                if (H == 47) {
                    ye8Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, ye8Var, vmcVarArr);
                }
            }
            ye8Var.N(i4);
        }
    }

    public static void b(long j, ye8 ye8Var, vmc[] vmcVarArr) {
        int A = ye8Var.A();
        if ((A & 64) != 0) {
            ye8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = ye8Var.b;
            for (vmc vmcVar : vmcVarArr) {
                ye8Var.N(i2);
                vmcVar.e(i, ye8Var);
                alf.q(j != -9223372036854775807L);
                vmcVar.a(j, 1, i, 0, null);
            }
        }
    }
}
