// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uj0 implements ht7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk0 b;

    public /* synthetic */ uj0(bk0 bk0Var, byte b) {
        this.a = b;
        this.b = bk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // ht7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(Object obj) {
        vl7 vl7Var;
        byte b = this.a;
        bk0 bk0Var = this.b;
        switch (b) {
            case 0:
                qj0 qj0Var = (qj0) obj;
                if (qj0Var != null) {
                    int i = qj0Var.a;
                    CharSequence charSequence = qj0Var.b;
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
                    Context n = bk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = pz5.a(n);
                        if ((a == null ? false : pz5.b(a)) && xud.b(bk0Var.m0.c())) {
                            bk0Var.T();
                            mk0 mk0Var = bk0Var.m0;
                            vl7Var = mk0Var.q;
                            if (vl7Var == null) {
                                vl7Var = new vl7();
                                mk0Var.q = vl7Var;
                            }
                            mk0.f(vl7Var, null);
                            break;
                        }
                    }
                    if (bk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = tne.a(bk0Var.n(), i);
                        }
                        mk0 mk0Var2 = bk0Var.m0;
                        if (i == 5) {
                            byte b2 = mk0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                bk0Var.V(i, charSequence);
                            }
                            bk0Var.P();
                        } else {
                            if (mk0Var2.u) {
                                bk0Var.U(i, charSequence);
                            } else {
                                bk0Var.X(charSequence);
                                Handler handler = bk0Var.l0;
                                rj0 rj0Var = new rj0(bk0Var, i, charSequence, (byte) 1);
                                Context n2 = bk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(rj0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(rj0Var, i3);
                            }
                            bk0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = bk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        bk0Var.U(i, charSequence);
                    }
                    mk0 mk0Var3 = bk0Var.m0;
                    vl7Var = mk0Var3.q;
                    if (vl7Var == null) {
                    }
                    mk0.f(vl7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    bk0Var.O(1);
                    bk0Var.P();
                    mk0 mk0Var4 = bk0Var.m0;
                    vl7 vl7Var2 = mk0Var4.v;
                    if (vl7Var2 == null) {
                        vl7Var2 = new vl7();
                        mk0Var4.v = vl7Var2;
                    }
                    mk0.f(vl7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
