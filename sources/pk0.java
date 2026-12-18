// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pk0 implements m58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk0 b;

    public /* synthetic */ pk0(wk0 wk0Var, byte b) {
        this.a = b;
        this.b = wk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // m58
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(Object obj) {
        ew7 ew7Var;
        byte b = this.a;
        wk0 wk0Var = this.b;
        switch (b) {
            case 0:
                lk0 lk0Var = (lk0) obj;
                if (lk0Var != null) {
                    int i = lk0Var.a;
                    CharSequence charSequence = lk0Var.b;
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
                    Context n = wk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = m96.a(n);
                        if ((a == null ? false : m96.b(a)) && bee.b(wk0Var.p0.c())) {
                            wk0Var.T();
                            hl0 hl0Var = wk0Var.p0;
                            ew7Var = hl0Var.q;
                            if (ew7Var == null) {
                                ew7Var = new ew7();
                                hl0Var.q = ew7Var;
                            }
                            hl0.f(ew7Var, null);
                            break;
                        }
                    }
                    if (wk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = r6f.a(wk0Var.n(), i);
                        }
                        hl0 hl0Var2 = wk0Var.p0;
                        if (i == 5) {
                            byte b2 = hl0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                wk0Var.V(i, charSequence);
                            }
                            wk0Var.P();
                        } else {
                            if (hl0Var2.u) {
                                wk0Var.U(i, charSequence);
                            } else {
                                wk0Var.X(charSequence);
                                Handler handler = wk0Var.o0;
                                mk0 mk0Var = new mk0(wk0Var, i, charSequence, (byte) 1);
                                Context n2 = wk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(mk0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(mk0Var, i3);
                            }
                            wk0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = wk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        wk0Var.U(i, charSequence);
                    }
                    hl0 hl0Var3 = wk0Var.p0;
                    ew7Var = hl0Var3.q;
                    if (ew7Var == null) {
                    }
                    hl0.f(ew7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    wk0Var.O(1);
                    wk0Var.P();
                    hl0 hl0Var4 = wk0Var.p0;
                    ew7 ew7Var2 = hl0Var4.v;
                    if (ew7Var2 == null) {
                        ew7Var2 = new ew7();
                        hl0Var4.v = ew7Var2;
                    }
                    hl0.f(ew7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
