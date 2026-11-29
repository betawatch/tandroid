// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ nh6(th6 th6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = th6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final th6 th6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                hm.c3(new Runnable() { // from class: ph6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        th6 th6Var2 = th6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = th6Var2.a;
                                l7 l7Var = th6Var2.c;
                                rj6 rj6Var = th6Var2.b0;
                                rj6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        th6Var2.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                th6Var2.r(false);
                                                l7Var.post(new rh6(th6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                th6Var2.c(true);
                                                rj6Var.J1(0, true, null, true);
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                            } else {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new nh6(th6Var2, tL_auth_signIn2, b3), 10);
                                        th6Var2.q();
                                    }
                                } else {
                                    th6Var2.S = false;
                                    rj6Var.K1(false, true);
                                    th6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", th6Var2.H);
                                        bundle.putString("phoneHash", th6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        rj6Var.J1(5, true, bundle, false);
                                    } else {
                                        rj6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    break;
                                }
                                break;
                            default:
                                th6Var2.S = false;
                                rj6 rj6Var2 = th6Var2.b0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", th6Var2.H);
                                        bundle2.putString("phoneHash", th6Var2.I);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        rj6Var2.J1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final th6 th6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                hm.c3(new Runnable() { // from class: ph6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        th6 th6Var22 = th6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = th6Var22.a;
                                l7 l7Var = th6Var22.c;
                                rj6 rj6Var = th6Var22.b0;
                                rj6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        th6Var22.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                th6Var22.r(false);
                                                l7Var.post(new rh6(th6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                th6Var22.c(true);
                                                rj6Var.J1(0, true, null, true);
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                            } else {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new nh6(th6Var22, tL_auth_signIn22, b3), 10);
                                        th6Var22.q();
                                    }
                                } else {
                                    th6Var22.S = false;
                                    rj6Var.K1(false, true);
                                    th6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", th6Var22.H);
                                        bundle.putString("phoneHash", th6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        rj6Var.J1(5, true, bundle, false);
                                    } else {
                                        rj6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    break;
                                }
                                break;
                            default:
                                th6Var22.S = false;
                                rj6 rj6Var2 = th6Var22.b0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", th6Var22.H);
                                        bundle2.putString("phoneHash", th6Var22.I);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        rj6Var2.J1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
        }
    }
}
