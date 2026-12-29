// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cyg {
    public static void a(long j, r88 r88Var, e0f[] e0fVarArr) {
        int i;
        while (true) {
            if (r88Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (r88Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = r88Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (r88Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = r88Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = r88Var.b + i3;
            if (i3 == -1 || i3 > r88Var.a()) {
                tgg.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = r88Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = r88Var.A();
                int H = r88Var.H();
                int m = H == 49 ? r88Var.m() : 0;
                int A4 = r88Var.A();
                if (H == 47) {
                    r88Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, r88Var, e0fVarArr);
                }
            }
            r88Var.N(i4);
        }
    }

    public static void b(long j, r88 r88Var, e0f[] e0fVarArr) {
        int A = r88Var.A();
        if ((A & 64) != 0) {
            r88Var.O(1);
            int i = (A & 31) * 3;
            int i2 = r88Var.b;
            for (e0f e0fVar : e0fVarArr) {
                r88Var.N(i2);
                e0fVar.e(i, r88Var);
                wyh.q(j != -9223372036854775807L);
                e0fVar.a(j, 1, i, 0, null);
            }
        }
    }
}
