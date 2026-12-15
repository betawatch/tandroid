// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dk0 implements lz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk0 b;

    public /* synthetic */ dk0(lk0 lk0Var, byte b) {
        this.a = b;
        this.b = lk0Var;
    }

    @Override // lz7
    public final void A2(Object obj) {
        byte b = this.a;
        String str = null;
        lk0 lk0Var = this.b;
        switch (b) {
            case 0:
                qk0 qk0Var = (qk0) obj;
                if (qk0Var != null) {
                    lk0Var.W(qk0Var);
                    wk0 wk0Var = lk0Var.m0;
                    fq7 fq7Var = wk0Var.p;
                    if (fq7Var == null) {
                        fq7Var = new fq7();
                        wk0Var.p = fq7Var;
                    }
                    wk0.f(fq7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (lk0Var.R()) {
                        lk0Var.T();
                    } else {
                        wk0 wk0Var2 = lk0Var.m0;
                        String str2 = wk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            sk0 sk0Var = wk0Var2.d;
                            if (sk0Var != null && (str = sk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = lk0Var.q(R.string.default_error_msg);
                        }
                        lk0Var.U(13, str);
                        lk0Var.O(2);
                    }
                    lk0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
