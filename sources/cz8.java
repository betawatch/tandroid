// default package

import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz8 implements yr7, as7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz8 b;

    public /* synthetic */ cz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override // yr7
    public final String c(int i) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                return hz8Var.P ? sc6.a0("MilesShort", null, 2131748173, Integer.valueOf(i)) : sc6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!hz8Var.P) {
                    if (i == 1) {
                        return sc6.a0("MetersShort", null, 2131748188, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return sc6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return sc6.a0("FootsShort", null, 2131750553, Integer.valueOf(ep7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return ck9.k(i, ".");
        }
    }

    @Override // as7
    public final void i(cs7 cs7Var, int i) {
        hz8 hz8Var = this.b;
        try {
            hz8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        hz8Var.c(true);
    }
}
