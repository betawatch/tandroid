// default package

import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b69 implements ky7, my7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g69 b;

    public /* synthetic */ b69(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override // ky7
    public final String c(int i) {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                return g69Var.P ? hi6.a0("MilesShort", null, 2131748138, Integer.valueOf(i)) : hi6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (!g69Var.P) {
                    if (i == 1) {
                        return hi6.a0("MetersShort", null, 2131748153, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return hi6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return hi6.a0("FootsShort", null, 2131750555, Integer.valueOf(rv7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return ps9.j(i, ".");
        }
    }

    @Override // my7
    public final void k(oy7 oy7Var, int i) {
        g69 g69Var = this.b;
        try {
            g69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        g69Var.c(true);
    }
}
