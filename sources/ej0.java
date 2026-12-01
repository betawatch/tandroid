// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ej0 implements jv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj0 b;

    public /* synthetic */ ej0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override // jv7
    public final void C0(Object obj) {
        byte b = this.a;
        String str = null;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                rj0 rj0Var = (rj0) obj;
                if (rj0Var != null) {
                    mj0Var.W(rj0Var);
                    xj0 xj0Var = mj0Var.m0;
                    cn7 cn7Var = xj0Var.p;
                    if (cn7Var == null) {
                        cn7Var = new cn7();
                        xj0Var.p = cn7Var;
                    }
                    xj0.f(cn7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (mj0Var.R()) {
                        mj0Var.T();
                    } else {
                        xj0 xj0Var2 = mj0Var.m0;
                        String str2 = xj0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            tj0 tj0Var = xj0Var2.d;
                            if (tj0Var != null && (str = tj0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = mj0Var.q(R.string.default_error_msg);
                        }
                        mj0Var.U(13, str);
                        mj0Var.O(2);
                    }
                    mj0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
