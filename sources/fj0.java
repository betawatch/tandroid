// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fj0 implements kv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj0 b;

    public /* synthetic */ fj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // kv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(Object obj) {
        cn7 cn7Var;
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                bj0 bj0Var = (bj0) obj;
                if (bj0Var != null) {
                    int i = bj0Var.a;
                    CharSequence charSequence = bj0Var.b;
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
                    Context n = mj0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = u06.a(n);
                        if ((a == null ? false : u06.b(a)) && eyd.b(mj0Var.m0.c())) {
                            mj0Var.T();
                            xj0 xj0Var = mj0Var.m0;
                            cn7Var = xj0Var.q;
                            if (cn7Var == null) {
                                cn7Var = new cn7();
                                xj0Var.q = cn7Var;
                            }
                            xj0.f(cn7Var, null);
                            break;
                        }
                    }
                    if (mj0Var.S()) {
                        if (charSequence == null) {
                            charSequence = hqe.a(mj0Var.n(), i);
                        }
                        xj0 xj0Var2 = mj0Var.m0;
                        if (i == 5) {
                            byte b2 = xj0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                mj0Var.V(i, charSequence);
                            }
                            mj0Var.P();
                        } else {
                            if (xj0Var2.u) {
                                mj0Var.U(i, charSequence);
                            } else {
                                mj0Var.X(charSequence);
                                Handler handler = mj0Var.l0;
                                cj0 cj0Var = new cj0(mj0Var, i, charSequence, (byte) 1);
                                Context n2 = mj0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(cj0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(cj0Var, i3);
                            }
                            mj0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = mj0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        mj0Var.U(i, charSequence);
                    }
                    xj0 xj0Var3 = mj0Var.m0;
                    cn7Var = xj0Var3.q;
                    if (cn7Var == null) {
                    }
                    xj0.f(cn7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    mj0Var.O(1);
                    mj0Var.P();
                    xj0 xj0Var4 = mj0Var.m0;
                    cn7 cn7Var2 = xj0Var4.v;
                    if (cn7Var2 == null) {
                        cn7Var2 = new cn7();
                        xj0Var4.v = cn7Var2;
                    }
                    xj0.f(cn7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
