// default package

import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o19 implements ku7, mu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t19 b;

    public /* synthetic */ o19(t19 t19Var, byte b) {
        this.a = b;
        this.b = t19Var;
    }

    @Override // ku7
    public final String c(int i) {
        byte b = this.a;
        t19 t19Var = this.b;
        switch (b) {
            case 0:
                return t19Var.P ? ve6.a0("MilesShort", null, 2131748173, Integer.valueOf(i)) : ve6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!t19Var.P) {
                    if (i == 1) {
                        return ve6.a0("MetersShort", null, 2131748188, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ve6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ve6.a0("FootsShort", null, 2131750553, Integer.valueOf(nr7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return mm9.j(i, ".");
        }
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        t19 t19Var = this.b;
        try {
            t19Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        t19Var.c(true);
    }
}
