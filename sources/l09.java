// default package

import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l09 implements gt7, it7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q09 b;

    public /* synthetic */ l09(q09 q09Var, byte b) {
        this.a = b;
        this.b = q09Var;
    }

    @Override // gt7
    public final String c(int i) {
        byte b = this.a;
        q09 q09Var = this.b;
        switch (b) {
            case 0:
                return q09Var.P ? xd6.a0("MilesShort", null, 2131748173, Integer.valueOf(i)) : xd6.a0("KMetersShort", null, 2131748807, Integer.valueOf(i));
            default:
                if (!q09Var.P) {
                    if (i == 1) {
                        return xd6.a0("MetersShort", null, 2131748188, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return xd6.a0("MetersShort", null, 2131748188, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return xd6.a0("FootsShort", null, 2131750553, Integer.valueOf(lq7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return jl9.j(i, ".");
        }
    }

    @Override // it7
    public final void e(kt7 kt7Var, int i) {
        q09 q09Var = this.b;
        try {
            q09Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        q09Var.c(true);
    }
}
