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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ oj6(uj6 uj6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = uj6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final uj6 uj6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ol.d3(new Runnable() { // from class: qj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uj6 uj6Var2 = uj6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = uj6Var2.a;
                                l7 l7Var = uj6Var2.c;
                                sl6 sl6Var = uj6Var2.b0;
                                sl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        uj6Var2.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                uj6Var2.r(false);
                                                l7Var.post(new sj6(uj6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                uj6Var2.c(true);
                                                sl6Var.J1(0, true, null, true);
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                                            } else {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) sl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new oj6(uj6Var2, tL_auth_signIn2, b3), 10);
                                        uj6Var2.q();
                                    }
                                } else {
                                    uj6Var2.S = false;
                                    sl6Var.K1(false, true);
                                    uj6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            sl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", uj6Var2.H);
                                        bundle.putString("phoneHash", uj6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        sl6Var.J1(5, true, bundle, false);
                                    } else {
                                        sl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                uj6Var2.S = false;
                                sl6 sl6Var2 = uj6Var2.b0;
                                sl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(sl6Var2.getParentActivity(), pf6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", uj6Var2.H);
                                        bundle2.putString("phoneHash", uj6Var2.I);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        sl6Var2.J1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final uj6 uj6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ol.d3(new Runnable() { // from class: qj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uj6 uj6Var22 = uj6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = uj6Var22.a;
                                l7 l7Var = uj6Var22.c;
                                sl6 sl6Var = uj6Var22.b0;
                                sl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        uj6Var22.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                uj6Var22.r(false);
                                                l7Var.post(new sj6(uj6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                uj6Var22.c(true);
                                                sl6Var.J1(0, true, null, true);
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                                            } else {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) sl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new oj6(uj6Var22, tL_auth_signIn22, b3), 10);
                                        uj6Var22.q();
                                    }
                                } else {
                                    uj6Var22.S = false;
                                    sl6Var.K1(false, true);
                                    uj6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            sl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", uj6Var22.H);
                                        bundle.putString("phoneHash", uj6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        sl6Var.J1(5, true, bundle, false);
                                    } else {
                                        sl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                uj6Var22.S = false;
                                sl6 sl6Var2 = uj6Var22.b0;
                                sl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(sl6Var2.getParentActivity(), pf6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", uj6Var22.H);
                                        bundle2.putString("phoneHash", uj6Var22.I);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        sl6Var2.J1(6, true, bundle2, false);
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
