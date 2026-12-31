// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lk0 implements ow7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk0 b;

    public /* synthetic */ lk0(tk0 tk0Var, byte b) {
        this.a = b;
        this.b = tk0Var;
    }

    @Override // ow7
    public final void x0(Object obj) {
        byte b = this.a;
        String str = null;
        tk0 tk0Var = this.b;
        switch (b) {
            case 0:
                yk0 yk0Var = (yk0) obj;
                if (yk0Var != null) {
                    tk0Var.W(yk0Var);
                    el0 el0Var = tk0Var.p0;
                    hn7 hn7Var = el0Var.p;
                    if (hn7Var == null) {
                        hn7Var = new hn7();
                        el0Var.p = hn7Var;
                    }
                    el0.f(hn7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (tk0Var.R()) {
                        tk0Var.T();
                    } else {
                        el0 el0Var2 = tk0Var.p0;
                        String str2 = el0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            al0 al0Var = el0Var2.d;
                            if (al0Var != null && (str = al0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = tk0Var.q(R.string.default_error_msg);
                        }
                        tk0Var.U(13, str);
                        tk0Var.O(2);
                    }
                    tk0Var.p0.e(false);
                    break;
                }
                break;
        }
    }
}
