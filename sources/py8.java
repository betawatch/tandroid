// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class py8 implements ct7, et7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry8 b;

    public /* synthetic */ py8(ry8 ry8Var, byte b) {
        this.a = b;
        this.b = ry8Var;
    }

    @Override // ct7
    public final String c(int i) {
        byte b = this.a;
        ry8 ry8Var = this.b;
        switch (b) {
            case 0:
                return ry8Var.S ? md6.a0("MilesShort", null, 2131748028, Integer.valueOf(i)) : md6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (!ry8Var.S) {
                    if (i == 1) {
                        return md6.a0("MetersShort", null, 2131748043, 50);
                    }
                    if (i > 1) {
                        i--;
                    }
                    return md6.a0("MetersShort", null, 2131748043, Integer.valueOf(i * 100));
                }
                if (i == 1) {
                    return md6.a0("FootsShort", null, 2131750519, Integer.valueOf(jq7.Y3));
                }
                if (i > 1) {
                    i--;
                }
                Locale locale = Locale.US;
                return dja.j(i, ".");
        }
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        ry8 ry8Var = this.b;
        try {
            ry8Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ry8Var.c(true);
    }
}
