// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ trd d;

    public /* synthetic */ nm6(vm6 vm6Var, Bundle bundle, trd trdVar, byte b) {
        this.a = b;
        this.b = vm6Var;
        this.c = bundle;
        this.d = trdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final vm6 vm6Var = this.b;
                final Bundle bundle = this.c;
                final trd trdVar = this.d;
                nm.h3(new Runnable() { // from class: qm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        trd trdVar2 = trdVar;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        vm6 vm6Var2 = vm6Var;
                        switch (b2) {
                            case 0:
                                kp6 kp6Var = vm6Var2.d0;
                                if (kp6Var.getParentActivity() != null) {
                                    vm6Var2.c0 = false;
                                    if (!(tLObject2 instanceof y8d)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) kp6Var).currentAccount;
                                                    qk.c0(i, tL_error2, kp6Var, trdVar2, new Object[0]);
                                                    break;
                                                } else {
                                                    kp6Var.a2(0, true, null, true);
                                                    kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vm6Var2.getContext());
                                                String M0 = fj6.M0(2131748335, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = nm.X2(fj6.a0(null, null, 2131748336, fj6.a(kh8.g().f("+" + vm6Var2.P))));
                                                h50.v(null, 2131747363, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        kp6Var.F1(bundle2, (y8d) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                kp6 kp6Var2 = vm6Var2.d0;
                                if (!(tLObject2 instanceof y8d)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) kp6Var2).currentAccount;
                                            qk.c0(i2, tL_error2, kp6Var2, trdVar2, new Object[0]);
                                            break;
                                        } else {
                                            kp6Var2.a2(0, true, null, true);
                                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    y8d y8dVar = (y8d) tLObject2;
                                    m8d m8dVar = y8dVar.type;
                                    if (m8dVar instanceof p8d) {
                                        m8dVar.email_pattern = vm6Var2.H.getString("emailPattern");
                                        vm6Var2.y = true;
                                    }
                                    kp6Var2.F1(bundle2, y8dVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final vm6 vm6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final trd trdVar2 = this.d;
                nm.h3(new Runnable() { // from class: qm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        trd trdVar22 = trdVar2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        vm6 vm6Var22 = vm6Var2;
                        switch (b22) {
                            case 0:
                                kp6 kp6Var = vm6Var22.d0;
                                if (kp6Var.getParentActivity() != null) {
                                    vm6Var22.c0 = false;
                                    if (!(tLObject2 instanceof y8d)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) kp6Var).currentAccount;
                                                    qk.c0(i, tL_error2, kp6Var, trdVar22, new Object[0]);
                                                    break;
                                                } else {
                                                    kp6Var.a2(0, true, null, true);
                                                    kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vm6Var22.getContext());
                                                String M0 = fj6.M0(2131748335, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = nm.X2(fj6.a0(null, null, 2131748336, fj6.a(kh8.g().f("+" + vm6Var22.P))));
                                                h50.v(null, 2131747363, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        kp6Var.F1(bundle22, (y8d) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                kp6 kp6Var2 = vm6Var22.d0;
                                if (!(tLObject2 instanceof y8d)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) kp6Var2).currentAccount;
                                            qk.c0(i2, tL_error2, kp6Var2, trdVar22, new Object[0]);
                                            break;
                                        } else {
                                            kp6Var2.a2(0, true, null, true);
                                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    y8d y8dVar = (y8d) tLObject2;
                                    m8d m8dVar = y8dVar.type;
                                    if (m8dVar instanceof p8d) {
                                        m8dVar.email_pattern = vm6Var22.H.getString("emailPattern");
                                        vm6Var22.y = true;
                                    }
                                    kp6Var2.F1(bundle22, y8dVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
