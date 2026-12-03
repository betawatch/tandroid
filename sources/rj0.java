// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rj0 implements aw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj0 b;

    public /* synthetic */ rj0(zj0 zj0Var, byte b) {
        this.a = b;
        this.b = zj0Var;
    }

    @Override // aw7
    public final void E0(Object obj) {
        byte b = this.a;
        String str = null;
        zj0 zj0Var = this.b;
        switch (b) {
            case 0:
                ek0 ek0Var = (ek0) obj;
                if (ek0Var != null) {
                    zj0Var.W(ek0Var);
                    kk0 kk0Var = zj0Var.m0;
                    sn7 sn7Var = kk0Var.p;
                    if (sn7Var == null) {
                        sn7Var = new sn7();
                        kk0Var.p = sn7Var;
                    }
                    kk0.f(sn7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (zj0Var.R()) {
                        zj0Var.T();
                    } else {
                        kk0 kk0Var2 = zj0Var.m0;
                        String str2 = kk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            gk0 gk0Var = kk0Var2.d;
                            if (gk0Var != null && (str = gk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = zj0Var.q(R.string.default_error_msg);
                        }
                        zj0Var.U(13, str);
                        zj0Var.O(2);
                    }
                    zj0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
