// default package

import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o59 implements sy7, uy7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q59 b;

    public /* synthetic */ o59(q59 q59Var, byte b) {
        this.a = b;
        this.b = q59Var;
    }

    @Override // sy7
    public final String b(int i) {
        byte b = this.a;
        q59 q59Var = this.b;
        switch (b) {
            case 0:
                return q59Var.S ? ki6.a0("MilesShort", null, 2131748061, Integer.valueOf(i)) : ki6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!q59Var.S) {
                    if (i == 1) {
                        return ki6.a0("MetersShort", null, 2131748076, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ki6.a0("MetersShort", null, 2131748076, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ki6.a0("FootsShort", null, 2131750519, Integer.valueOf(yv7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return emb.j(i, ".");
        }
    }

    @Override // uy7
    public final void f(wy7 wy7Var, int i) {
        q59 q59Var = this.b;
        try {
            q59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        q59Var.c(true);
    }
}
