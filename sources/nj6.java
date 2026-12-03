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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj6 b;
    public final /* synthetic */ TLRPC.TL_auth_signIn c;

    public /* synthetic */ nj6(tj6 tj6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = tj6Var;
        this.c = tL_auth_signIn;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final tj6 tj6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ol.d3(new Runnable() { // from class: pj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tj6 tj6Var2 = tj6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = tj6Var2.a;
                                l7 l7Var = tj6Var2.c;
                                rl6 rl6Var = tj6Var2.b0;
                                rl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        tj6Var2.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                tj6Var2.r(false);
                                                l7Var.post(new rj6(tj6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                tj6Var2.c(true);
                                                rl6Var.J1(0, true, null, true);
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                                            } else {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) rl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new nj6(tj6Var2, tL_auth_signIn2, b3), 10);
                                        tj6Var2.q();
                                    }
                                } else {
                                    tj6Var2.S = false;
                                    rl6Var.K1(false, true);
                                    tj6Var2.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", tj6Var2.H);
                                        bundle.putString("phoneHash", tj6Var2.I);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        rl6Var.J1(5, true, bundle, false);
                                    } else {
                                        rl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                tj6Var2.S = false;
                                rl6 rl6Var2 = tj6Var2.b0;
                                rl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(rl6Var2.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", tj6Var2.H);
                                        bundle2.putString("phoneHash", tj6Var2.I);
                                        bundle2.putString("code", tL_auth_signIn2.phone_code);
                                        rl6Var2.J1(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final tj6 tj6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ol.d3(new Runnable() { // from class: pj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tj6 tj6Var22 = tj6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = tj6Var22.a;
                                l7 l7Var = tj6Var22.c;
                                rl6 rl6Var = tj6Var22.b0;
                                rl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        tj6Var22.S = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                tj6Var22.r(false);
                                                l7Var.post(new rj6(tj6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                tj6Var22.c(true);
                                                rl6Var.J1(0, true, null, true);
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                                            } else {
                                                rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i = ((e) rl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new nj6(tj6Var22, tL_auth_signIn22, b3), 10);
                                        tj6Var22.q();
                                    }
                                } else {
                                    tj6Var22.S = false;
                                    rl6Var.K1(false, true);
                                    tj6Var22.q();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rl6Var.s0 = tL_help_termsOfService;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", tj6Var22.H);
                                        bundle.putString("phoneHash", tj6Var22.I);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        rl6Var.J1(5, true, bundle, false);
                                    } else {
                                        rl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    break;
                                }
                                break;
                            default:
                                tj6Var22.S = false;
                                rl6 rl6Var2 = tj6Var22.b0;
                                rl6Var2.K1(false, true);
                                if (tL_error2 != null) {
                                    rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                    break;
                                } else {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(rl6Var2.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", tj6Var22.H);
                                        bundle2.putString("phoneHash", tj6Var22.I);
                                        bundle2.putString("code", tL_auth_signIn22.phone_code);
                                        rl6Var2.J1(6, true, bundle2, false);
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
