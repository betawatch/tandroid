// default package

import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements av7, cv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k29 b;

    public /* synthetic */ f29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override // av7
    public final String c(int i) {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                return k29Var.P ? of6.a0("MilesShort", null, 2131748170, Integer.valueOf(i)) : of6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!k29Var.P) {
                    if (i == 1) {
                        return of6.a0("MetersShort", null, 2131748185, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return of6.a0("MetersShort", null, 2131748185, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return of6.a0("FootsShort", null, 2131750553, Integer.valueOf(ds7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return cn9.k(i, ".");
        }
    }

    @Override // cv7
    public final void e(ev7 ev7Var, int i) {
        k29 k29Var = this.b;
        try {
            k29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        k29Var.c(true);
    }
}
