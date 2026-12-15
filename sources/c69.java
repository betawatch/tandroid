// default package

import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c69 implements ly7, ny7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h69 b;

    public /* synthetic */ c69(h69 h69Var, byte b) {
        this.a = b;
        this.b = h69Var;
    }

    @Override // ly7
    public final String c(int i) {
        byte b = this.a;
        h69 h69Var = this.b;
        switch (b) {
            case 0:
                return h69Var.P ? ii6.a0("MilesShort", null, 2131748138, Integer.valueOf(i)) : ii6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (!h69Var.P) {
                    if (i == 1) {
                        return ii6.a0("MetersShort", null, 2131748153, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ii6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ii6.a0("FootsShort", null, 2131750555, Integer.valueOf(sv7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return qs9.j(i, ".");
        }
    }

    @Override // ny7
    public final void k(py7 py7Var, int i) {
        h69 h69Var = this.b;
        try {
            h69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        h69Var.c(true);
    }
}
