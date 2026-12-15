// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ek0 implements iz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk0 b;

    public /* synthetic */ ek0(lk0 lk0Var, byte b) {
        this.a = b;
        this.b = lk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // iz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(Object obj) {
        cq7 cq7Var;
        byte b = this.a;
        lk0 lk0Var = this.b;
        switch (b) {
            case 0:
                ak0 ak0Var = (ak0) obj;
                if (ak0Var != null) {
                    int i = ak0Var.a;
                    CharSequence charSequence = ak0Var.b;
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                            break;
                        case 6:
                        default:
                            i = 8;
                            break;
                    }
                    Context n = lk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = f46.a(n);
                        if ((a == null ? false : f46.b(a)) && l3e.b(lk0Var.m0.c())) {
                            lk0Var.T();
                            wk0 wk0Var = lk0Var.m0;
                            cq7Var = wk0Var.q;
                            if (cq7Var == null) {
                                cq7Var = new cq7();
                                wk0Var.q = cq7Var;
                            }
                            wk0.f(cq7Var, null);
                            break;
                        }
                    }
                    if (lk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = pve.a(lk0Var.n(), i);
                        }
                        wk0 wk0Var2 = lk0Var.m0;
                        if (i == 5) {
                            byte b2 = wk0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                lk0Var.V(i, charSequence);
                            }
                            lk0Var.P();
                        } else {
                            if (wk0Var2.u) {
                                lk0Var.U(i, charSequence);
                            } else {
                                lk0Var.X(charSequence);
                                Handler handler = lk0Var.l0;
                                bk0 bk0Var = new bk0(lk0Var, i, charSequence, (byte) 1);
                                Context n2 = lk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(bk0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(bk0Var, i3);
                            }
                            lk0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = lk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        lk0Var.U(i, charSequence);
                    }
                    wk0 wk0Var3 = lk0Var.m0;
                    cq7Var = wk0Var3.q;
                    if (cq7Var == null) {
                    }
                    wk0.f(cq7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    lk0Var.O(1);
                    lk0Var.P();
                    wk0 wk0Var4 = lk0Var.m0;
                    cq7 cq7Var2 = wk0Var4.v;
                    if (cq7Var2 == null) {
                        cq7Var2 = new cq7();
                        wk0Var4.v = cq7Var2;
                    }
                    wk0.f(cq7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
