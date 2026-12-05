// default package

import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n39 implements lw7, nw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t39 b;

    public /* synthetic */ n39(t39 t39Var, byte b) {
        this.a = b;
        this.b = t39Var;
    }

    @Override // lw7
    public final String c(int i) {
        byte b = this.a;
        t39 t39Var = this.b;
        switch (b) {
            case 0:
                return t39Var.P ? ag6.a0("MilesShort", null, 2131748170, Integer.valueOf(i)) : ag6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!t39Var.P) {
                    if (i == 1) {
                        return ag6.a0("MetersShort", null, 2131748185, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ag6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ag6.a0("FootsShort", null, 2131750553, Integer.valueOf(rt7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return io9.j(i, ".");
        }
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        t39 t39Var = this.b;
        try {
            t39Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        t39Var.c(true);
    }
}
