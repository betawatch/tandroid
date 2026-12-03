// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sj0 implements zv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj0 b;

    public /* synthetic */ sj0(zj0 zj0Var, byte b) {
        this.a = b;
        this.b = zj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // zv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(Object obj) {
        rn7 rn7Var;
        byte b = this.a;
        zj0 zj0Var = this.b;
        switch (b) {
            case 0:
                oj0 oj0Var = (oj0) obj;
                if (oj0Var != null) {
                    int i = oj0Var.a;
                    CharSequence charSequence = oj0Var.b;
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
                    Context n = zj0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = o16.a(n);
                        if ((a == null ? false : o16.b(a)) && dzd.b(zj0Var.m0.c())) {
                            zj0Var.T();
                            kk0 kk0Var = zj0Var.m0;
                            rn7Var = kk0Var.q;
                            if (rn7Var == null) {
                                rn7Var = new rn7();
                                kk0Var.q = rn7Var;
                            }
                            kk0.f(rn7Var, null);
                            break;
                        }
                    }
                    if (zj0Var.S()) {
                        if (charSequence == null) {
                            charSequence = fre.a(zj0Var.n(), i);
                        }
                        kk0 kk0Var2 = zj0Var.m0;
                        if (i == 5) {
                            byte b2 = kk0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                zj0Var.V(i, charSequence);
                            }
                            zj0Var.P();
                        } else {
                            if (kk0Var2.u) {
                                zj0Var.U(i, charSequence);
                            } else {
                                zj0Var.X(charSequence);
                                Handler handler = zj0Var.l0;
                                pj0 pj0Var = new pj0(zj0Var, i, charSequence, (byte) 1);
                                Context n2 = zj0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(pj0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(pj0Var, i3);
                            }
                            zj0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = zj0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        zj0Var.U(i, charSequence);
                    }
                    kk0 kk0Var3 = zj0Var.m0;
                    rn7Var = kk0Var3.q;
                    if (rn7Var == null) {
                    }
                    kk0.f(rn7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    zj0Var.O(1);
                    zj0Var.P();
                    kk0 kk0Var4 = zj0Var.m0;
                    rn7 rn7Var2 = kk0Var4.v;
                    if (rn7Var2 == null) {
                        rn7Var2 = new rn7();
                        kk0Var4.v = rn7Var2;
                    }
                    kk0.f(rn7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
