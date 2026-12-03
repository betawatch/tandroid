// default package

import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g29 implements bv7, dv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l29 b;

    public /* synthetic */ g29(l29 l29Var, byte b) {
        this.a = b;
        this.b = l29Var;
    }

    @Override // bv7
    public final String c(int i) {
        byte b = this.a;
        l29 l29Var = this.b;
        switch (b) {
            case 0:
                return l29Var.P ? pf6.a0("MilesShort", null, 2131748170, Integer.valueOf(i)) : pf6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!l29Var.P) {
                    if (i == 1) {
                        return pf6.a0("MetersShort", null, 2131748185, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return pf6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return pf6.a0("FootsShort", null, 2131750553, Integer.valueOf(es7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return dn9.k(i, ".");
        }
    }

    @Override // dv7
    public final void e(fv7 fv7Var, int i) {
        l29 l29Var = this.b;
        try {
            l29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        l29Var.c(true);
    }
}
