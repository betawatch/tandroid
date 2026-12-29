// default package

import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class g79 implements yz7, a08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i79 b;

    public /* synthetic */ g79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override // yz7
    public final String b(int i) {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                return i79Var.S ? fj6.a0("MilesShort", null, 2131748028, Integer.valueOf(i)) : fj6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!i79Var.S) {
                    if (i == 1) {
                        return fj6.a0("MetersShort", null, 2131748043, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return fj6.a0("MetersShort", null, 2131748043, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return fj6.a0("FootsShort", null, 2131750519, Integer.valueOf(ex7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return mob.j(i, ".");
        }
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        i79 i79Var = this.b;
        try {
            i79Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        i79Var.c(true);
    }
}
