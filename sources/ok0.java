// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ok0 implements m58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk0 b;

    public /* synthetic */ ok0(wk0 wk0Var, byte b) {
        this.a = b;
        this.b = wk0Var;
    }

    @Override // m58
    public final void b1(Object obj) {
        byte b = this.a;
        String str = null;
        wk0 wk0Var = this.b;
        switch (b) {
            case 0:
                bl0 bl0Var = (bl0) obj;
                if (bl0Var != null) {
                    wk0Var.W(bl0Var);
                    hl0 hl0Var = wk0Var.p0;
                    ew7 ew7Var = hl0Var.p;
                    if (ew7Var == null) {
                        ew7Var = new ew7();
                        hl0Var.p = ew7Var;
                    }
                    hl0.f(ew7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (wk0Var.R()) {
                        wk0Var.T();
                    } else {
                        hl0 hl0Var2 = wk0Var.p0;
                        String str2 = hl0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            dl0 dl0Var = hl0Var2.d;
                            if (dl0Var != null && (str = dl0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = wk0Var.q(R.string.default_error_msg);
                        }
                        wk0Var.U(13, str);
                        wk0Var.O(2);
                    }
                    wk0Var.p0.e(false);
                    break;
                }
                break;
        }
    }
}
