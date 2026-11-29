// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tj0 implements ht7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk0 b;

    public /* synthetic */ tj0(bk0 bk0Var, byte b) {
        this.a = b;
        this.b = bk0Var;
    }

    @Override // ht7
    public final void d1(Object obj) {
        byte b = this.a;
        String str = null;
        bk0 bk0Var = this.b;
        switch (b) {
            case 0:
                gk0 gk0Var = (gk0) obj;
                if (gk0Var != null) {
                    bk0Var.W(gk0Var);
                    mk0 mk0Var = bk0Var.m0;
                    vl7 vl7Var = mk0Var.p;
                    if (vl7Var == null) {
                        vl7Var = new vl7();
                        mk0Var.p = vl7Var;
                    }
                    mk0.f(vl7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (bk0Var.R()) {
                        bk0Var.T();
                    } else {
                        mk0 mk0Var2 = bk0Var.m0;
                        String str2 = mk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            ik0 ik0Var = mk0Var2.d;
                            if (ik0Var != null && (str = ik0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = bk0Var.q(R.string.default_error_msg);
                        }
                        bk0Var.U(13, str);
                        bk0Var.O(2);
                    }
                    bk0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
