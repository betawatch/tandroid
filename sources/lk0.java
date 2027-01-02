// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lk0 implements yt7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk0 b;

    public /* synthetic */ lk0(sk0 sk0Var, byte b) {
        this.a = b;
        this.b = sk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // yt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D1(Object obj) {
        sk7 sk7Var;
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                hk0 hk0Var = (hk0) obj;
                if (hk0Var != null) {
                    int i = hk0Var.a;
                    CharSequence charSequence = hk0Var.b;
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
                    Context n = sk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = dz5.a(n);
                        if ((a == null ? false : dz5.b(a)) && t1h.b(sk0Var.p0.c())) {
                            sk0Var.T();
                            cl0 cl0Var = sk0Var.p0;
                            sk7Var = cl0Var.q;
                            if (sk7Var == null) {
                                sk7Var = new sk7();
                                cl0Var.q = sk7Var;
                            }
                            cl0.f(sk7Var, null);
                            break;
                        }
                    }
                    if (sk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = dwh.a(sk0Var.n(), i);
                        }
                        cl0 cl0Var2 = sk0Var.p0;
                        if (i == 5) {
                            byte b2 = cl0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                sk0Var.V(i, charSequence);
                            }
                            sk0Var.P();
                        } else {
                            if (cl0Var2.u) {
                                sk0Var.U(i, charSequence);
                            } else {
                                sk0Var.X(charSequence);
                                Handler handler = sk0Var.o0;
                                ik0 ik0Var = new ik0(sk0Var, i, charSequence, (byte) 1);
                                Context n2 = sk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(ik0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(ik0Var, i3);
                            }
                            sk0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = sk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        sk0Var.U(i, charSequence);
                    }
                    cl0 cl0Var3 = sk0Var.p0;
                    sk7Var = cl0Var3.q;
                    if (sk7Var == null) {
                    }
                    cl0.f(sk7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    sk0Var.O(1);
                    sk0Var.P();
                    cl0 cl0Var4 = sk0Var.p0;
                    sk7 sk7Var2 = cl0Var4.v;
                    if (sk7Var2 == null) {
                        sk7Var2 = new sk7();
                        cl0Var4.v = sk7Var2;
                    }
                    cl0.f(sk7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
