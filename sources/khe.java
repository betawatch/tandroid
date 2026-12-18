// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class khe {
    public static void a(long j, jd8 jd8Var, rkc[] rkcVarArr) {
        int i;
        while (true) {
            if (jd8Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (jd8Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = jd8Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (jd8Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = jd8Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = jd8Var.b + i3;
            if (i3 == -1 || i3 > jd8Var.a()) {
                v0e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = jd8Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = jd8Var.A();
                int H = jd8Var.H();
                int m = H == 49 ? jd8Var.m() : 0;
                int A4 = jd8Var.A();
                if (H == 47) {
                    jd8Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, jd8Var, rkcVarArr);
                }
            }
            jd8Var.N(i4);
        }
    }

    public static void b(long j, jd8 jd8Var, rkc[] rkcVarArr) {
        int A = jd8Var.A();
        if ((A & 64) != 0) {
            jd8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = jd8Var.b;
            for (rkc rkcVar : rkcVarArr) {
                jd8Var.N(i2);
                rkcVar.e(i, jd8Var);
                nif.q(j != -9223372036854775807L);
                rkcVar.a(j, 1, i, 0, null);
            }
        }
    }
}
