// default package

import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld9 implements k58, m58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd9 b;

    public /* synthetic */ ld9(qd9 qd9Var, byte b) {
        this.a = b;
        this.b = qd9Var;
    }

    @Override // k58
    public final String c(int i) {
        byte b = this.a;
        qd9 qd9Var = this.b;
        switch (b) {
            case 0:
                return qd9Var.S ? oo6.a0("MilesShort", null, 2131748061, Integer.valueOf(i)) : oo6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!qd9Var.S) {
                    if (i == 1) {
                        return oo6.a0("MetersShort", null, 2131748076, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return oo6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return oo6.a0("FootsShort", null, 2131750519, Integer.valueOf(q28.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return uwb.i(i, ".");
        }
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        qd9 qd9Var = this.b;
        try {
            qd9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qd9Var.c(true);
    }
}
