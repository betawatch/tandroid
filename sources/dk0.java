// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dk0 implements p08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk0 b;

    public /* synthetic */ dk0(kk0 kk0Var, byte b) {
        this.a = b;
        this.b = kk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // p08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(Object obj) {
        hr7 hr7Var;
        byte b = this.a;
        kk0 kk0Var = this.b;
        switch (b) {
            case 0:
                zj0 zj0Var = (zj0) obj;
                if (zj0Var != null) {
                    int i = zj0Var.a;
                    CharSequence charSequence = zj0Var.b;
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
                    Context n = kk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = t46.a(n);
                        if ((a == null ? false : t46.b(a)) && c6e.b(kk0Var.m0.c())) {
                            kk0Var.T();
                            vk0 vk0Var = kk0Var.m0;
                            hr7Var = vk0Var.q;
                            if (hr7Var == null) {
                                hr7Var = new hr7();
                                vk0Var.q = hr7Var;
                            }
                            vk0.f(hr7Var, null);
                            break;
                        }
                    }
                    if (kk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = wye.a(kk0Var.n(), i);
                        }
                        vk0 vk0Var2 = kk0Var.m0;
                        if (i == 5) {
                            byte b2 = vk0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                kk0Var.V(i, charSequence);
                            }
                            kk0Var.P();
                        } else {
                            if (vk0Var2.u) {
                                kk0Var.U(i, charSequence);
                            } else {
                                kk0Var.X(charSequence);
                                Handler handler = kk0Var.l0;
                                ak0 ak0Var = new ak0(kk0Var, i, charSequence, (byte) 1);
                                Context n2 = kk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(ak0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(ak0Var, i3);
                            }
                            kk0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = kk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        kk0Var.U(i, charSequence);
                    }
                    vk0 vk0Var3 = kk0Var.m0;
                    hr7Var = vk0Var3.q;
                    if (hr7Var == null) {
                    }
                    vk0.f(hr7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    kk0Var.O(1);
                    kk0Var.P();
                    vk0 vk0Var4 = kk0Var.m0;
                    hr7 hr7Var2 = vk0Var4.v;
                    if (hr7Var2 == null) {
                        hr7Var2 = new hr7();
                        vk0Var4.v = hr7Var2;
                    }
                    vk0.f(hr7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
