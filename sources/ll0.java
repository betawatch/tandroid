// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ll0 implements w68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl0 b;

    public /* synthetic */ ll0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    @Override // w68
    public final void V0(Object obj) {
        byte b = this.a;
        String str = null;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                yl0 yl0Var = (yl0) obj;
                if (yl0Var != null) {
                    tl0Var.W(yl0Var);
                    em0 em0Var = tl0Var.p0;
                    lx7 lx7Var = em0Var.p;
                    if (lx7Var == null) {
                        lx7Var = new lx7();
                        em0Var.p = lx7Var;
                    }
                    em0.f(lx7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (tl0Var.R()) {
                        tl0Var.T();
                    } else {
                        em0 em0Var2 = tl0Var.p0;
                        String str2 = em0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            am0 am0Var = em0Var2.d;
                            if (am0Var != null && (str = am0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = tl0Var.q(R.string.default_error_msg);
                        }
                        tl0Var.U(13, str);
                        tl0Var.O(2);
                    }
                    tl0Var.p0.e(false);
                    break;
                }
                break;
        }
    }
}
