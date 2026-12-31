// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mk0 implements ow7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk0 b;

    public /* synthetic */ mk0(tk0 tk0Var, byte b) {
        this.a = b;
        this.b = tk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // ow7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(Object obj) {
        hn7 hn7Var;
        byte b = this.a;
        tk0 tk0Var = this.b;
        switch (b) {
            case 0:
                ik0 ik0Var = (ik0) obj;
                if (ik0Var != null) {
                    int i = ik0Var.a;
                    CharSequence charSequence = ik0Var.b;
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
                    Context n = tk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = f16.a(n);
                        if ((a == null ? false : f16.b(a)) && a2h.b(tk0Var.p0.c())) {
                            tk0Var.T();
                            el0 el0Var = tk0Var.p0;
                            hn7Var = el0Var.q;
                            if (hn7Var == null) {
                                hn7Var = new hn7();
                                el0Var.q = hn7Var;
                            }
                            el0.f(hn7Var, null);
                            break;
                        }
                    }
                    if (tk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = fwh.a(tk0Var.n(), i);
                        }
                        el0 el0Var2 = tk0Var.p0;
                        if (i == 5) {
                            byte b2 = el0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                tk0Var.V(i, charSequence);
                            }
                            tk0Var.P();
                        } else {
                            if (el0Var2.u) {
                                tk0Var.U(i, charSequence);
                            } else {
                                tk0Var.X(charSequence);
                                Handler handler = tk0Var.o0;
                                jk0 jk0Var = new jk0(tk0Var, i, charSequence, (byte) 1);
                                Context n2 = tk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(jk0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(jk0Var, i3);
                            }
                            tk0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = tk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        tk0Var.U(i, charSequence);
                    }
                    el0 el0Var3 = tk0Var.p0;
                    hn7Var = el0Var3.q;
                    if (hn7Var == null) {
                    }
                    el0.f(hn7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    tk0Var.O(1);
                    tk0Var.P();
                    el0 el0Var4 = tk0Var.p0;
                    hn7 hn7Var2 = el0Var4.v;
                    if (hn7Var2 == null) {
                        hn7Var2 = new hn7();
                        el0Var4.v = hn7Var2;
                    }
                    el0.f(hn7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
