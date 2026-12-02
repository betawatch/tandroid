// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.TL_auth_resetLoginEmail d;

    public /* synthetic */ ci6(ki6 ki6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = ki6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ki6 ki6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                gl.d3(new Runnable() { // from class: fi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = tL_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        ki6 ki6Var2 = ki6Var;
                        switch (b2) {
                            case 0:
                                xk6 xk6Var = ki6Var2.a0;
                                if (xk6Var.getParentActivity() != null) {
                                    ki6Var2.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) xk6Var).currentAccount;
                                                    ij.c0(i, tL_error2, xk6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    xk6Var.J1(0, true, null, true);
                                                    xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ki6Var2.getContext());
                                                String M0 = ue6.M0(2131748472, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M0;
                                                hdVar.U = gl.T2(ue6.a0(null, null, 2131748473, ue6.a(pb8.f().e("+" + ki6Var2.M))));
                                                m00.u(null, 2131747545, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        xk6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xk6 xk6Var2 = ki6Var2.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) xk6Var2).currentAccount;
                                            ij.c0(i2, tL_error2, xk6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            xk6Var2.J1(0, true, null, true);
                                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ki6Var2.E.getString("emailPattern");
                                        ki6Var2.y = true;
                                    }
                                    xk6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ki6 ki6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                gl.d3(new Runnable() { // from class: fi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail22 = tL_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        ki6 ki6Var22 = ki6Var2;
                        switch (b22) {
                            case 0:
                                xk6 xk6Var = ki6Var22.a0;
                                if (xk6Var.getParentActivity() != null) {
                                    ki6Var22.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) xk6Var).currentAccount;
                                                    ij.c0(i, tL_error2, xk6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    xk6Var.J1(0, true, null, true);
                                                    xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ki6Var22.getContext());
                                                String M0 = ue6.M0(2131748472, null);
                                                hd hdVar = alertDialog$Builder.a;
                                                hdVar.S = M0;
                                                hdVar.U = gl.T2(ue6.a0(null, null, 2131748473, ue6.a(pb8.f().e("+" + ki6Var22.M))));
                                                m00.u(null, 2131747545, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        xk6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xk6 xk6Var2 = ki6Var22.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) xk6Var2).currentAccount;
                                            ij.c0(i2, tL_error2, xk6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            xk6Var2.J1(0, true, null, true);
                                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ki6Var22.E.getString("emailPattern");
                                        ki6Var22.y = true;
                                    }
                                    xk6Var2.q1(bundle22, tL_auth_sentCode, true);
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
