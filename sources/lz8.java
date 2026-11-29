// default package

import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz8 implements js7, ls7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz8 b;

    public /* synthetic */ lz8(qz8 qz8Var, byte b) {
        this.a = b;
        this.b = qz8Var;
    }

    @Override // js7
    public final String c(int i) {
        byte b = this.a;
        qz8 qz8Var = this.b;
        switch (b) {
            case 0:
                return qz8Var.P ? nd6.a0("MilesShort", null, 2131748149, Integer.valueOf(i)) : nd6.a0("KMetersShort", null, 2131748783, Integer.valueOf(i));
            default:
                if (!qz8Var.P) {
                    if (i == 1) {
                        return nd6.a0("MetersShort", null, 2131748164, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return nd6.a0("MetersShort", null, 2131748164, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return nd6.a0("FootsShort", null, 2131750529, Integer.valueOf(op7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return mk9.k(i, ".");
        }
    }

    @Override // ls7
    public final void e(ns7 ns7Var, int i) {
        qz8 qz8Var = this.b;
        try {
            qz8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qz8Var.c(true);
    }
}
