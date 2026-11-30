// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ti0 implements fu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj0 b;

    public /* synthetic */ ti0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override // fu7
    public final void d1(Object obj) {
        byte b = this.a;
        String str = null;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                gj0 gj0Var = (gj0) obj;
                if (gj0Var != null) {
                    bj0Var.W(gj0Var);
                    mj0 mj0Var = bj0Var.m0;
                    cm7 cm7Var = mj0Var.p;
                    if (cm7Var == null) {
                        cm7Var = new cm7();
                        mj0Var.p = cm7Var;
                    }
                    mj0.f(cm7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (bj0Var.R()) {
                        bj0Var.T();
                    } else {
                        mj0 mj0Var2 = bj0Var.m0;
                        String str2 = mj0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            ij0 ij0Var = mj0Var2.d;
                            if (ij0Var != null && (str = ij0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = bj0Var.q(R.string.default_error_msg);
                        }
                        bj0Var.U(13, str);
                        bj0Var.O(2);
                    }
                    bj0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
