// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.TL_auth_resetLoginEmail d;

    public /* synthetic */ nj6(vj6 vj6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final vj6 vj6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                ul.e3(new Runnable() { // from class: qj6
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
                        vj6 vj6Var2 = vj6Var;
                        switch (b2) {
                            case 0:
                                im6 im6Var = vj6Var2.a0;
                                if (im6Var.getParentActivity() != null) {
                                    vj6Var2.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) im6Var).currentAccount;
                                                    xj.c0(i, tL_error2, im6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    im6Var.J1(0, true, null, true);
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vj6Var2.getContext());
                                                String M0 = fg6.M0(2131748473, null);
                                                wd wdVar = alertDialog$Builder.a;
                                                wdVar.S = M0;
                                                wdVar.U = ul.U2(fg6.a0(null, null, 2131748474, fg6.a(ud8.g().f("+" + vj6Var2.M))));
                                                f10.u(null, 2131747506, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        im6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                im6 im6Var2 = vj6Var2.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) im6Var2).currentAccount;
                                            xj.c0(i2, tL_error2, im6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            im6Var2.J1(0, true, null, true);
                                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = vj6Var2.E.getString("emailPattern");
                                        vj6Var2.y = true;
                                    }
                                    im6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final vj6 vj6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                ul.e3(new Runnable() { // from class: qj6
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
                        vj6 vj6Var22 = vj6Var2;
                        switch (b22) {
                            case 0:
                                im6 im6Var = vj6Var22.a0;
                                if (im6Var.getParentActivity() != null) {
                                    vj6Var22.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) im6Var).currentAccount;
                                                    xj.c0(i, tL_error2, im6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    im6Var.J1(0, true, null, true);
                                                    im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vj6Var22.getContext());
                                                String M0 = fg6.M0(2131748473, null);
                                                wd wdVar = alertDialog$Builder.a;
                                                wdVar.S = M0;
                                                wdVar.U = ul.U2(fg6.a0(null, null, 2131748474, fg6.a(ud8.g().f("+" + vj6Var22.M))));
                                                f10.u(null, 2131747506, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        im6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                im6 im6Var2 = vj6Var22.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) im6Var2).currentAccount;
                                            xj.c0(i2, tL_error2, im6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            im6Var2.J1(0, true, null, true);
                                            im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = vj6Var22.E.getString("emailPattern");
                                        vj6Var22.y = true;
                                    }
                                    im6Var2.q1(bundle22, tL_auth_sentCode, true);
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
