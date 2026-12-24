// default package

import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe9 implements d68, f68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te9 b;

    public /* synthetic */ oe9(te9 te9Var, byte b) {
        this.a = b;
        this.b = te9Var;
    }

    @Override // d68
    public final String c(int i) {
        byte b = this.a;
        te9 te9Var = this.b;
        switch (b) {
            case 0:
                return te9Var.S ? xo6.a0("MilesShort", null, 2131748058, Integer.valueOf(i)) : xo6.a0("KMetersShort", null, 2131748700, Integer.valueOf(i));
            default:
                if (!te9Var.S) {
                    if (i == 1) {
                        return xo6.a0("MetersShort", null, 2131748073, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return xo6.a0("MetersShort", null, 2131748073, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return xo6.a0("FootsShort", null, 2131750519, Integer.valueOf(j38.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return dg9.m(i, ".");
        }
    }

    @Override // f68
    public final void g(h68 h68Var, int i) {
        te9 te9Var = this.b;
        try {
            te9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        te9Var.c(true);
    }
}
