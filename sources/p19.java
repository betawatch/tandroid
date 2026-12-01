// default package

import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p19 implements lu7, nu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u19 b;

    public /* synthetic */ p19(u19 u19Var, byte b) {
        this.a = b;
        this.b = u19Var;
    }

    @Override // lu7
    public final String c(int i) {
        byte b = this.a;
        u19 u19Var = this.b;
        switch (b) {
            case 0:
                return u19Var.P ? ue6.a0("MilesShort", null, 2131748173, Integer.valueOf(i)) : ue6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!u19Var.P) {
                    if (i == 1) {
                        return ue6.a0("MetersShort", null, 2131748188, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ue6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ue6.a0("FootsShort", null, 2131750553, Integer.valueOf(or7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return nm9.j(i, ".");
        }
    }

    @Override // nu7
    public final void e(pu7 pu7Var, int i) {
        u19 u19Var = this.b;
        try {
            u19Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        u19Var.c(true);
    }
}
