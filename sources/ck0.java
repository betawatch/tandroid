// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ck0 implements p08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk0 b;

    public /* synthetic */ ck0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    @Override // p08
    public final void P0(Object obj) {
        byte b = this.a;
        String str = null;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                pk0 pk0Var = (pk0) obj;
                if (pk0Var != null) {
                    kk0Var.W(pk0Var);
                    vk0 vk0Var = kk0Var.m0;
                    hr7 hr7Var = vk0Var.p;
                    if (hr7Var == null) {
                        hr7Var = new hr7();
                        vk0Var.p = hr7Var;
                    }
                    vk0.f(hr7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (kk0Var.R()) {
                        kk0Var.T();
                    } else {
                        vk0 vk0Var2 = kk0Var.m0;
                        String str2 = vk0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            rk0 rk0Var = vk0Var2.d;
                            if (rk0Var != null && (str = rk0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = kk0Var.q(R.string.default_error_msg);
                        }
                        kk0Var.U(13, str);
                        kk0Var.O(2);
                    }
                    kk0Var.m0.e(false);
                    break;
                }
                break;
        }
    }
}
