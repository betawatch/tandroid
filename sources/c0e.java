// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class c0e {
    public static void a(long j, i18 i18Var, v5c[] v5cVarArr) {
        int i;
        while (true) {
            if (i18Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i18Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = i18Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (i18Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = i18Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = i18Var.b + i3;
            if (i3 == -1 || i3 > i18Var.a()) {
                xjd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = i18Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = i18Var.A();
                int H = i18Var.H();
                int m = H == 49 ? i18Var.m() : 0;
                int A4 = i18Var.A();
                if (H == 47) {
                    i18Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, i18Var, v5cVarArr);
                }
            }
            i18Var.N(i4);
        }
    }

    public static void b(long j, i18 i18Var, v5c[] v5cVarArr) {
        int A = i18Var.A();
        if ((A & 64) != 0) {
            i18Var.O(1);
            int i = (A & 31) * 3;
            int i2 = i18Var.b;
            for (v5c v5cVar : v5cVarArr) {
                i18Var.N(i2);
                v5cVar.e(i, i18Var);
                u0f.p(j != -9223372036854775807L);
                v5cVar.a(j, 1, i, 0, null);
            }
        }
    }
}
