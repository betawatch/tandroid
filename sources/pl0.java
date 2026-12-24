// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pl0 implements b78 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl0 b;

    public /* synthetic */ pl0(wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wl0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // b78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(Object obj) {
        px7 px7Var;
        byte b = this.a;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                ll0 ll0Var = (ll0) obj;
                if (ll0Var != null) {
                    int i = ll0Var.a;
                    CharSequence charSequence = ll0Var.b;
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
                    Context n = wl0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = ua6.a(n);
                        if ((a == null ? false : ua6.b(a)) && sge.b(wl0Var.p0.c())) {
                            wl0Var.T();
                            hm0 hm0Var = wl0Var.p0;
                            px7Var = hm0Var.q;
                            if (px7Var == null) {
                                px7Var = new px7();
                                hm0Var.q = px7Var;
                            }
                            hm0.f(px7Var, null);
                            break;
                        }
                    }
                    if (wl0Var.S()) {
                        if (charSequence == null) {
                            charSequence = e9f.a(wl0Var.n(), i);
                        }
                        hm0 hm0Var2 = wl0Var.p0;
                        if (i == 5) {
                            byte b2 = hm0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                wl0Var.V(i, charSequence);
                            }
                            wl0Var.P();
                        } else {
                            if (hm0Var2.u) {
                                wl0Var.U(i, charSequence);
                            } else {
                                wl0Var.X(charSequence);
                                Handler handler = wl0Var.o0;
                                ml0 ml0Var = new ml0(wl0Var, i, charSequence, (byte) 1);
                                Context n2 = wl0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(ml0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(ml0Var, i3);
                            }
                            wl0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = wl0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        wl0Var.U(i, charSequence);
                    }
                    hm0 hm0Var3 = wl0Var.p0;
                    px7Var = hm0Var3.q;
                    if (px7Var == null) {
                    }
                    hm0.f(px7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    wl0Var.O(1);
                    wl0Var.P();
                    hm0 hm0Var4 = wl0Var.p0;
                    px7 px7Var2 = hm0Var4.v;
                    if (px7Var2 == null) {
                        px7Var2 = new px7();
                        hm0Var4.v = px7Var2;
                    }
                    hm0.f(px7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
