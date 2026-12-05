// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sj0 implements jx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak0 b;

    public /* synthetic */ sj0(ak0 ak0Var, byte b) {
        this.a = b;
        this.b = ak0Var;
    }

    @Override // jx7
    public final void C0(Object obj) {
        byte b = this.a;
        String str = null;
        ak0 ak0Var = this.b;
        switch (b) {
            case 0:
                fk0 fk0Var = (fk0) obj;
                if (fk0Var != null) {
                    ak0Var.W(fk0Var);
                    lk0 lk0Var = ak0Var.m0;
                    do7 do7Var = lk0Var.p;
                    if (do7Var == null) {
                        do7Var = new do7();
                        lk0Var.p = do7Var;
                    }
                    lk0.f(do7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (ak0Var.R()) {
                        ak0Var.T();
                    } else {
                        lk0 lk0Var2 = ak0Var.m0;
                        String str2 = lk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            hk0 hk0Var = lk0Var2.d;
                            if (hk0Var != null && (str = hk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = ak0Var.q(R.string.default_error_msg);
                        }
                        ak0Var.U(13, str);
                        ak0Var.O(2);
                    }
                    ak0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
