// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sk0 implements v08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk0 b;

    public /* synthetic */ sk0(zk0 zk0Var, byte b) {
        this.a = b;
        this.b = zk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // v08
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(Object obj) {
        mr7 mr7Var;
        byte b = this.a;
        zk0 zk0Var = this.b;
        switch (b) {
            case 0:
                ok0 ok0Var = (ok0) obj;
                if (ok0Var != null) {
                    int i = ok0Var.a;
                    CharSequence charSequence = ok0Var.b;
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
                    Context n = zk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = q46.a(n);
                        if ((a == null ? false : q46.b(a)) && lug.b(zk0Var.p0.c())) {
                            zk0Var.T();
                            kl0 kl0Var = zk0Var.p0;
                            mr7Var = kl0Var.q;
                            if (mr7Var == null) {
                                mr7Var = new mr7();
                                kl0Var.q = mr7Var;
                            }
                            kl0.f(mr7Var, null);
                            break;
                        }
                    }
                    if (zk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = fnh.a(zk0Var.n(), i);
                        }
                        kl0 kl0Var2 = zk0Var.p0;
                        if (i == 5) {
                            byte b2 = kl0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                zk0Var.V(i, charSequence);
                            }
                            zk0Var.P();
                        } else {
                            if (kl0Var2.u) {
                                zk0Var.U(i, charSequence);
                            } else {
                                zk0Var.X(charSequence);
                                Handler handler = zk0Var.o0;
                                pk0 pk0Var = new pk0(zk0Var, i, charSequence, (byte) 1);
                                Context n2 = zk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(pk0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(pk0Var, i3);
                            }
                            zk0Var.p0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = zk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        zk0Var.U(i, charSequence);
                    }
                    kl0 kl0Var3 = zk0Var.p0;
                    mr7Var = kl0Var3.q;
                    if (mr7Var == null) {
                    }
                    kl0.f(mr7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    zk0Var.O(1);
                    zk0Var.P();
                    kl0 kl0Var4 = zk0Var.p0;
                    mr7 mr7Var2 = kl0Var4.v;
                    if (mr7Var2 == null) {
                        mr7Var2 = new mr7();
                        kl0Var4.v = mr7Var2;
                    }
                    kl0.f(mr7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
