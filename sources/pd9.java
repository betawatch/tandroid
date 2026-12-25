// default package

import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd9 implements p58, r58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud9 b;

    public /* synthetic */ pd9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override // p58
    public final String c(int i) {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                return ud9Var.S ? uo6.a0("MilesShort", null, 2131748061, Integer.valueOf(i)) : uo6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!ud9Var.S) {
                    if (i == 1) {
                        return uo6.a0("MetersShort", null, 2131748076, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return uo6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return uo6.a0("FootsShort", null, 2131750519, Integer.valueOf(v28.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return bxb.i(i, ".");
        }
    }

    @Override // r58
    public final void g(t58 t58Var, int i) {
        ud9 ud9Var = this.b;
        try {
            ud9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ud9Var.c(true);
    }
}
