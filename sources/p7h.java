// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class p7h {
    public static void a(long j, h48 h48Var, m8f[] m8fVarArr) {
        int i;
        while (true) {
            if (h48Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (h48Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = h48Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (h48Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = h48Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = h48Var.b + i3;
            if (i3 == -1 || i3 > h48Var.a()) {
                log.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = h48Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = h48Var.A();
                int H = h48Var.H();
                int m = H == 49 ? h48Var.m() : 0;
                int A4 = h48Var.A();
                if (H == 47) {
                    h48Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, h48Var, m8fVarArr);
                }
            }
            h48Var.N(i4);
        }
    }

    public static void b(long j, h48 h48Var, m8f[] m8fVarArr) {
        int A = h48Var.A();
        if ((A & 64) != 0) {
            h48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = h48Var.b;
            for (m8f m8fVar : m8fVarArr) {
                h48Var.N(i2);
                m8fVar.e(i, h48Var);
                a7i.q(j != -9223372036854775807L);
                m8fVar.a(j, 1, i, 0, null);
            }
        }
    }
}
