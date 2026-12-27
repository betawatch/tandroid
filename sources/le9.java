// default package

import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le9 implements y58, a68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe9 b;

    public /* synthetic */ le9(qe9 qe9Var, byte b) {
        this.a = b;
        this.b = qe9Var;
    }

    @Override // y58
    public final String c(int i) {
        byte b = this.a;
        qe9 qe9Var = this.b;
        switch (b) {
            case 0:
                return qe9Var.S ? qo6.a0("MilesShort", null, 2131748061, Integer.valueOf(i)) : qo6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!qe9Var.S) {
                    if (i == 1) {
                        return qo6.a0("MetersShort", null, 2131748076, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return qo6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return qo6.a0("FootsShort", null, 2131750519, Integer.valueOf(e38.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return ayb.i(i, ".");
        }
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
        qe9 qe9Var = this.b;
        try {
            qe9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qe9Var.c(true);
    }
}
