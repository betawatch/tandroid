// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ol0 implements b78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl0 b;

    public /* synthetic */ ol0(wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wl0Var;
    }

    @Override // b78
    public final void k1(Object obj) {
        byte b = this.a;
        String str = null;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                bm0 bm0Var = (bm0) obj;
                if (bm0Var != null) {
                    wl0Var.W(bm0Var);
                    hm0 hm0Var = wl0Var.p0;
                    px7 px7Var = hm0Var.p;
                    if (px7Var == null) {
                        px7Var = new px7();
                        hm0Var.p = px7Var;
                    }
                    hm0.f(px7Var, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    if (wl0Var.R()) {
                        wl0Var.T();
                    } else {
                        hm0 hm0Var2 = wl0Var.p0;
                        String str2 = hm0Var2.i;
                        if (str2 != null) {
                            str = str2;
                        } else {
                            dm0 dm0Var = hm0Var2.d;
                            if (dm0Var != null && (str = dm0Var.c) == null) {
                                str = "";
                            }
                        }
                        if (str == null) {
                            str = wl0Var.q(R.string.default_error_msg);
                        }
                        wl0Var.U(13, str);
                        wl0Var.O(2);
                    }
                    wl0Var.p0.e(false);
                    break;
                }
                break;
        }
    }
}
