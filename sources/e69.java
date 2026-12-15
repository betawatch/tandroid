// default package

import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e69 implements ny7, py7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j69 b;

    public /* synthetic */ e69(j69 j69Var, byte b) {
        this.a = b;
        this.b = j69Var;
    }

    @Override // ny7
    public final String c(int i) {
        byte b = this.a;
        j69 j69Var = this.b;
        switch (b) {
            case 0:
                return j69Var.P ? ki6.a0("MilesShort", null, 2131748138, Integer.valueOf(i)) : ki6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (!j69Var.P) {
                    if (i == 1) {
                        return ki6.a0("MetersShort", null, 2131748153, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return ki6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return ki6.a0("FootsShort", null, 2131750555, Integer.valueOf(uv7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return ss9.j(i, ".");
        }
    }

    @Override // py7
    public final void k(ry7 ry7Var, int i) {
        j69 j69Var = this.b;
        try {
            j69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        j69Var.c(true);
    }
}
