// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ml0 implements w68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl0 b;

    public /* synthetic */ ml0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // w68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(Object obj) {
        lx7 lx7Var;
        byte b = this.a;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                il0 il0Var = (il0) obj;
                if (il0Var != null) {
                    int i = il0Var.a;
                    CharSequence charSequence = il0Var.b;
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
                    Context n = tl0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = ma6.a(n);
                        if ((a == null ? false : ma6.b(a)) && b0g.b(tl0Var.p0.c())) {
                            tl0Var.T();
                            em0 em0Var = tl0Var.p0;
                            lx7Var = em0Var.q;
                            if (lx7Var == null) {
                                lx7Var = new lx7();
                                em0Var.q = lx7Var;
                            }
                            em0.f(lx7Var, null);
                            break;
                        }
                    }
                    if (tl0Var.S()) {
                        if (charSequence == null) {
                            charSequence = osg.a(tl0Var.n(), i);
                        }
                        em0 em0Var2 = tl0Var.p0;
                        if (i == 5) {
                            byte b2 = em0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                tl0Var.V(i, charSequence);
                            }
                            tl0Var.P();
                        } else {
                            if (em0Var2.u) {
                                tl0Var.U(i, charSequence);
                            } else {
                                tl0Var.X(charSequence);
                                Handler handler = tl0Var.o0;
                                jl0 jl0Var = new jl0(tl0Var, i, charSequence, (byte) 1);
                                Context n2 = tl0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(jl0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(jl0Var, i3);
                            }
                            tl0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = tl0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        tl0Var.U(i, charSequence);
                    }
                    em0 em0Var3 = tl0Var.p0;
                    lx7Var = em0Var3.q;
                    if (lx7Var == null) {
                    }
                    em0.f(lx7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    tl0Var.O(1);
                    tl0Var.P();
                    em0 em0Var4 = tl0Var.p0;
                    lx7 lx7Var2 = em0Var4.v;
                    if (lx7Var2 == null) {
                        lx7Var2 = new lx7();
                        em0Var4.v = lx7Var2;
                    }
                    em0.f(lx7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
