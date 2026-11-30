// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ TLRPC.TL_auth_resetLoginEmail d;

    public /* synthetic */ fh6(nh6 nh6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = nh6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final nh6 nh6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                hl.d3(new Runnable() { // from class: ih6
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
                        nh6 nh6Var2 = nh6Var;
                        switch (b2) {
                            case 0:
                                ak6 ak6Var = nh6Var2.a0;
                                if (ak6Var.getParentActivity() != null) {
                                    nh6Var2.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ak6Var).currentAccount;
                                                    jj.c0(i, tL_error2, ak6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                                    break;
                                                } else {
                                                    ak6Var.I1(0, true, null, true);
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nh6Var2.getContext());
                                                String M0 = xd6.M0(2131748475, null);
                                                id idVar = alertDialog$Builder.a;
                                                idVar.S = M0;
                                                idVar.U = hl.T2(xd6.a0(null, null, 2131748476, xd6.a(ka8.f().e("+" + nh6Var2.M))));
                                                b00.u(null, 2131747550, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ak6Var.p1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ak6 ak6Var2 = nh6Var2.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ak6Var2).currentAccount;
                                            jj.c0(i2, tL_error2, ak6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                            break;
                                        } else {
                                            ak6Var2.I1(0, true, null, true);
                                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = nh6Var2.E.getString("emailPattern");
                                        nh6Var2.y = true;
                                    }
                                    ak6Var2.p1(bundle2, tL_auth_sentCode, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final nh6 nh6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                hl.d3(new Runnable() { // from class: ih6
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
                        nh6 nh6Var22 = nh6Var2;
                        switch (b22) {
                            case 0:
                                ak6 ak6Var = nh6Var22.a0;
                                if (ak6Var.getParentActivity() != null) {
                                    nh6Var22.W = false;
                                    if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) ak6Var).currentAccount;
                                                    jj.c0(i, tL_error2, ak6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                                    break;
                                                } else {
                                                    ak6Var.I1(0, true, null, true);
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nh6Var22.getContext());
                                                String M0 = xd6.M0(2131748475, null);
                                                id idVar = alertDialog$Builder.a;
                                                idVar.S = M0;
                                                idVar.U = hl.T2(xd6.a0(null, null, 2131748476, xd6.a(ka8.f().e("+" + nh6Var22.M))));
                                                b00.u(null, 2131747550, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        ak6Var.p1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ak6 ak6Var2 = nh6Var22.a0;
                                if (!(tLObject2 instanceof TLRPC.TL_auth_sentCode)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) ak6Var2).currentAccount;
                                            jj.c0(i2, tL_error2, ak6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                            break;
                                        } else {
                                            ak6Var2.I1(0, true, null, true);
                                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = nh6Var22.E.getString("emailPattern");
                                        nh6Var22.y = true;
                                    }
                                    ak6Var2.p1(bundle22, tL_auth_sentCode, true);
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
