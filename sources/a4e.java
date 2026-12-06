// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class a4e {
    public static void a(long j, r48 r48Var, p9c[] p9cVarArr) {
        int i;
        while (true) {
            if (r48Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (r48Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = r48Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (r48Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = r48Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = r48Var.b + i3;
            if (i3 == -1 || i3 > r48Var.a()) {
                vnd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = r48Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = r48Var.A();
                int H = r48Var.H();
                int m = H == 49 ? r48Var.m() : 0;
                int A4 = r48Var.A();
                if (H == 47) {
                    r48Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, r48Var, p9cVarArr);
                }
            }
            r48Var.N(i4);
        }
    }

    public static void b(long j, r48 r48Var, p9c[] p9cVarArr) {
        int A = r48Var.A();
        if ((A & 64) != 0) {
            r48Var.O(1);
            int i = (A & 31) * 3;
            int i2 = r48Var.b;
            for (p9c p9cVar : p9cVarArr) {
                r48Var.N(i2);
                p9cVar.e(i, r48Var);
                u4f.p(j != -9223372036854775807L);
                p9cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
