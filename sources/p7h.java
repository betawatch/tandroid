// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class p7h {
    public static void a(long j, r18 r18Var, p8f[] p8fVarArr) {
        int i;
        while (true) {
            if (r18Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (r18Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = r18Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (r18Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = r18Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = r18Var.b + i3;
            if (i3 == -1 || i3 > r18Var.a()) {
                dog.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = r18Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = r18Var.A();
                int H = r18Var.H();
                int m = H == 49 ? r18Var.m() : 0;
                int A4 = r18Var.A();
                if (H == 47) {
                    r18Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, r18Var, p8fVarArr);
                }
            }
            r18Var.N(i4);
        }
    }

    public static void b(long j, r18 r18Var, p8f[] p8fVarArr) {
        int A = r18Var.A();
        if ((A & 64) != 0) {
            r18Var.O(1);
            int i = (A & 31) * 3;
            int i2 = r18Var.b;
            for (p8f p8fVar : p8fVarArr) {
                r18Var.N(i2);
                p8fVar.e(i, r18Var);
                d7i.q(j != -9223372036854775807L);
                p8fVar.a(j, 1, i, 0, null);
            }
        }
    }
}
