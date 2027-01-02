// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kk0 implements yt7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk0 b;

    public /* synthetic */ kk0(sk0 sk0Var, byte b) {
        this.a = b;
        this.b = sk0Var;
    }

    @Override // yt7
    public final void D1(Object obj) {
        byte b = this.a;
        String str = null;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                wk0 wk0Var = (wk0) obj;
                if (wk0Var != null) {
                    sk0Var.W(wk0Var);
                    cl0 cl0Var = sk0Var.p0;
                    sk7 sk7Var = cl0Var.p;
                    if (sk7Var == null) {
                        sk7Var = new sk7();
                        cl0Var.p = sk7Var;
                    }
                    cl0.f(sk7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (sk0Var.R()) {
                        sk0Var.T();
                    } else {
                        cl0 cl0Var2 = sk0Var.p0;
                        String str2 = cl0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            yk0 yk0Var = cl0Var2.d;
                            if (yk0Var != null && (str = yk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = sk0Var.q(R.string.default_error_msg);
                        }
                        sk0Var.U(13, str);
                        sk0Var.O(2);
                    }
                    sk0Var.p0.e(false);
                    break;
                }
                break;
        }
    }
}
