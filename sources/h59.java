// default package

import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h59 implements xx7, zx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m59 b;

    public /* synthetic */ h59(m59 m59Var, byte b) {
        this.a = b;
        this.b = m59Var;
    }

    @Override // xx7
    public final String d(int i) {
        byte b = this.a;
        m59 m59Var = this.b;
        switch (b) {
            case 0:
                return m59Var.P ? kh6.a0("MilesShort", null, 2131748162, Integer.valueOf(i)) : kh6.a0("KMetersShort", null, 2131748799, Integer.valueOf(i));
            default:
                if (!m59Var.P) {
                    if (i == 1) {
                        return kh6.a0("MetersShort", null, 2131748177, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return kh6.a0("MetersShort", null, 2131748177, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return kh6.a0("FootsShort", null, 2131750554, Integer.valueOf(dv7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return op9.k(i, ".");
        }
    }

    @Override // zx7
    public final void i(by7 by7Var, int i) {
        m59 m59Var = this.b;
        try {
            m59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        m59Var.c(true);
    }
}
